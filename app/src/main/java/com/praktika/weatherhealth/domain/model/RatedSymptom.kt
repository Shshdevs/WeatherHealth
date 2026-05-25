package com.praktika.weatherhealth.domain.model

import com.praktika.weatherhealth.domain.enums.Symptom

data class RatedSymptom(
    val count: Int,
    val symptom: Symptom
)