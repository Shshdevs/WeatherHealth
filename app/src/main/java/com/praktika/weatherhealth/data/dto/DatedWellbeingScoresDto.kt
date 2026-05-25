package com.praktika.weatherhealth.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class DatedWellbeingScoresDto(
    val date: String = "",
    val score: Float = 0f,
)