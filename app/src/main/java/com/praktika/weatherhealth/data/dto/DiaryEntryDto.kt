package com.praktika.weatherhealth.data.dto

import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable

@Serializable
data class DiaryEntryDto(
    val id: String? = "",
    val createdAt: @Contextual Any? = null,
    val localDate: String = "",
    val localTime: String = "",
    val hour: Int = 0,
    val timeOfDay: String = "MORNING",

    val wellbeingScore: Int = 5,
    val stressScore: Int = 1,
    val sleepHours: Double = 8.0,
    val pulse: Int? = null,

    val activityLevel: String = "MEDIUM",
    val symptoms: List<String> = emptyList(),

    val waterLiters: Float = 0.0f,
    val caffeineCups: Int = 0,
    val medicationsTaken: Boolean = false,
)