package com.praktika.weatherhealth.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class PredictionPeriodDto(
    val fromHour: Int,
    val toHour: Int,
    val timeOfDay: String
)
