package com.praktika.weatherhealth.domain.repository

import com.praktika.weatherhealth.domain.model.Location

interface LocationRepository {
    suspend fun getCurrentLocation(): Location
}