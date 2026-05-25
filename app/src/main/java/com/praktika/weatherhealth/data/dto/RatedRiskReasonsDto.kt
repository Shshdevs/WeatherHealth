package com.praktika.weatherhealth.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class RatedRiskReasonsDto(
    val count: Int = 0,
    val riskReason: String = ""
)