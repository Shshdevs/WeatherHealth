package com.praktika.weatherhealth.data.sources

import android.Manifest
import android.util.Log
import androidx.annotation.RequiresPermission
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.messaging.FirebaseMessaging
import com.praktika.weatherhealth.data.dto.UserDto
import com.praktika.weatherhealth.platform.location.LocationManager
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class UserSourceImpl(
    private val firestore: FirebaseFirestore,
    private val fcm: FirebaseMessaging,
    private val locationManager: LocationManager,
) : UserSource {
    override suspend fun registerUserDeviceToken(userId: String): Result<Unit> = try {
        val token = fcm.token.await()
        firestore.collection(USERS_COLLECTION).document(userId).update("token", token)
            .await()
        Result.success(Unit)
    } catch (e: Exception){
        Log.d("User token", e.toString())
        Result.failure(e)
    }

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    override suspend fun createUser(user: UserDto): Result<Unit> {
        return try {
            var user = user.copy()
            val location = locationManager.getCurrentLocation()
            fcm.token.addOnSuccessListener {
                user = user.copy(token = it)
            }.await()
            firestore.collection(USERS_COLLECTION).document(user.id).set(
                user.copy(
                    createdAt = Timestamp.now(),
                    latitude = location.latitude,
                    longitude = location.longitude
                )
            ).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Log.d("UserCreate", e.toString())
            Result.failure(e)
        }
    }

    override fun observeUser(userId: String): Flow<Result<UserDto>> {
        return callbackFlow {
            val listener = firestore.collection(USERS_COLLECTION)
                .document(userId)
                .addSnapshotListener { snapshot, error ->
                    if (error != null) {
                        trySend(Result.failure(error))
                        return@addSnapshotListener
                    }

                    val user = snapshot
                        ?.toObject(UserDto::class.java)

                    if (user != null) {
                        trySend(Result.success(user))
                    } else {
                        trySend(Result.failure(Exception("User not found")))
                    }
                }

            awaitClose { listener.remove() }
        }
    }

    override suspend fun updateUser(user: UserDto): Result<Unit> {
        return try {
            firestore.collection(USERS_COLLECTION)
                .document(user.id)
                .set(user)
                .await()

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getUserIfExists(userId: String): Result<UserDto?> = try {
        val user = firestore.collection(USERS_COLLECTION)
            .document(userId)
            .get()
            .await()
            .toObject(UserDto::class.java)
        Log.d("UserExists", user.toString())

        Result.success(user)
    } catch (e: Exception) {
        Log.d("UserExists", e.toString())
        Result.failure(e)
    }

    companion object {
        const val USERS_COLLECTION = "users"
    }
}