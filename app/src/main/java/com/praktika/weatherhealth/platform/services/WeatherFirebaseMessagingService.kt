package com.praktika.weatherhealth.platform.services

import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.core.app.NotificationCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.data.mappers.toForecastDayType
import com.praktika.weatherhealth.data.mappers.toSymptomOrNull
import com.praktika.weatherhealth.domain.extensions.toStringRes

class WeatherFirebaseMessagingService : FirebaseMessagingService() {

    @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
    override fun onNewToken(token: String) {
        super.onNewToken(token)
        Log.d(TAG, "Refreshed FCM token: $token")
        sendRegistrationTokenToServer(token)
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)


        val symptoms = message.data["predictedSymptoms"]?.split(',')
            ?.mapNotNull { it.toSymptomOrNull()?.toStringRes() }
            ?.map { getString(it) }

        val title = getString(R.string.notification_forecast_title) + ' ' + getString(
            message.data["forecastDayType"]?.toForecastDayType()?.toStringRes()
                ?: R.string.notification_tomorrow
        )
        val body =
            if (symptoms?.isNotEmpty() == true) getString(R.string.notification_bad_day) + "\n" +
                    getString(R.string.notification_symptoms) + ' ' + symptoms.joinToString(", ")
                .lowercase() + ". " + getString(
                R.string.notification_check_recommendations
            )
            else getString(R.string.notification_good_day)
        showNotification(title, body)
    }

    @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
    private fun sendRegistrationTokenToServer(token: String) {
        val user = FirebaseAuth.getInstance().currentUser

        if (user == null) {
            Log.w(TAG, "Cannot save FCM token: user is not signed in")
            return
        }

        val firestore = FirebaseFirestore.getInstance()

        firestore
            .collection("users")
            .document(user.uid)
            .update("token", token)
            .addOnSuccessListener {
                Log.d(TAG, "FCM token saved successfully")
            }
            .addOnFailureListener { exception ->
                Log.e(TAG, "Failed to save FCM token", exception)
            }
    }

    private fun showNotification(title: String, body: String) {
        val channelId = "weather_health_alerts"

        val notificationManager =
            getSystemService(NOTIFICATION_SERVICE) as NotificationManager

        val channel = NotificationChannel(
            channelId,
            "Weather alerts",
            NotificationManager.IMPORTANCE_HIGH
        )
        notificationManager.createNotificationChannel(channel)

        val notification = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.cloud)
            .setContentTitle(title)
            .setContentText(body)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        notificationManager.notify(System.currentTimeMillis().toInt(), notification)
    }

    companion object {
        private const val TAG = "FCMService"
    }
}