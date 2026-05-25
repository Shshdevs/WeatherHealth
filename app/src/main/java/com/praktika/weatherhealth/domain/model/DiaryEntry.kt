package com.praktika.weatherhealth.domain.model

import com.praktika.weatherhealth.domain.enums.ActivityLevel
import com.praktika.weatherhealth.domain.enums.Symptom
import com.praktika.weatherhealth.domain.enums.TimeOfDay

data class DiaryEntry(
    val id: String? = null,
    val createdAt: Any? = null,

    val localDate: String = "",
    val localTime: String = "",
    val hour: Int = 0,
    val timeOfDay: TimeOfDay = TimeOfDay.MORNING,

    val wellbeingScore: Int = 5,
    val stressScore: Int = 1,
    val sleepHours: Double = 8.0,
    val pulse: Int? = null,

    val activityLevel: ActivityLevel = ActivityLevel.MEDIUM,
    val symptoms: List<Symptom> = emptyList(),

    val waterLiters: Float = 0.0f,
    val caffeineCups: Int = 0,

    val medicationsTaken: Boolean = false,
)