package com.praktika.weatherhealth.data.repository

import android.Manifest
import androidx.annotation.RequiresPermission
import com.praktika.weatherhealth.domain.repository.LocationRepository
import com.praktika.weatherhealth.domain.model.Location
import com.praktika.weatherhealth.platform.location.LocationManager

class LocationRepositoryImpl(
    private val locationManager: LocationManager
) : LocationRepository {

    @RequiresPermission(allOf = [Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION])
    override suspend fun getCurrentLocation(): Location {
        return locationManager.getCurrentLocation()
    }
}