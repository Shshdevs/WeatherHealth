package com.praktika.weatherhealth.domain.model

import com.praktika.weatherhealth.domain.enums.TimeOfDay

data class PredictionPeriod(
    val fromHour: Int,
    val toHour: Int,
    val timeOfDay: TimeOfDay
)