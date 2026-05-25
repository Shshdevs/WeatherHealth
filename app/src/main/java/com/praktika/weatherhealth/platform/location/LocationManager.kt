package com.praktika.weatherhealth.platform.location

import android.Manifest
import android.content.Context
import androidx.annotation.RequiresPermission
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.praktika.weatherhealth.domain.model.Location
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class LocationManager(context: Context) {
    private val fusedLocationManager: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(context)

    @androidx.annotation.RequiresPermission(allOf = [android.Manifest.permission.ACCESS_FINE_LOCATION, android.Manifest.permission.ACCESS_COARSE_LOCATION])
    suspend fun getCurrentLocation(): Location {
        return getFreshLocation()
            ?: getLastKnownLocation()
            ?: throw IllegalStateException(
                "Location is unavailable. Ask user to enable GPS or choose city manually."
            )
    }

    @RequiresPermission(
        allOf = [
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ]
    )
    private suspend fun getFreshLocation(): Location? {
        return suspendCancellableCoroutine { continuation ->
            val cancellationTokenSource =
                com.google.android.gms.tasks.CancellationTokenSource()

            fusedLocationManager.getCurrentLocation(
                Priority.PRIORITY_HIGH_ACCURACY,
                cancellationTokenSource.token
            )
                .addOnSuccessListener { androidLocation ->
                    if (continuation.isActive) {
                        continuation.resume(
                            androidLocation?.let {
                                Location(
                                    latitude = it.latitude,
                                    longitude = it.longitude
                                )
                            }
                        )
                    }
                }
                .addOnFailureListener { error ->
                    if (continuation.isActive) {
                        continuation.resumeWithException(error)
                    }
                }
                .addOnCanceledListener {
                    if (continuation.isActive) {
                        continuation.cancel()
                    }
                }

            continuation.invokeOnCancellation {
                cancellationTokenSource.cancel()
            }
        }
    }

    @RequiresPermission(
        allOf = [
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ]
    )
    private suspend fun getLastKnownLocation(): Location? {
        return suspendCancellableCoroutine { continuation ->
            fusedLocationManager.lastLocation
                .addOnSuccessListener { androidLocation ->
                    if (continuation.isActive) {
                        continuation.resume(
                            androidLocation?.let {
                                Location(
                                    latitude = it.latitude,
                                    longitude = it.longitude
                                )
                            }
                        )
                    }
                }
                .addOnFailureListener { error ->
                    if (continuation.isActive) {
                        continuation.resumeWithException(error)
                    }
                }
                .addOnCanceledListener {
                    if (continuation.isActive) {
                        continuation.cancel()
                    }
                }
        }
    }
}