package com.praktika.weatherhealth.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class RatedSymptomDto(
    val count: Int = 0,
    val symptom: String = ""
)