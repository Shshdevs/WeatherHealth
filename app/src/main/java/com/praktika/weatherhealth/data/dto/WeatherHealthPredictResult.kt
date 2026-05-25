package com.praktika.weatherhealth.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class WeatherHealthPredictResult(
    val status_code: Int,
    val userId: String,
    val healthCategory: String,
    val createdEntry: String? = null,
    val location: LocationDto,
    val predictions: List<PredictionDto>
)
