package com.praktika.weatherhealth.domain.model

import com.praktika.weatherhealth.domain.enums.RiskReason

data class RatedRiskReason(
    val count: Int,
    val riskReason: RiskReason
)