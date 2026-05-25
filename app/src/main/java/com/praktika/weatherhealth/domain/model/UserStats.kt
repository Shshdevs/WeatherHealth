package com.praktika.weatherhealth.domain.model

data class UserStats(
    val ratedRiskReasons: List<RatedRiskReason>,
    val symptomsRated: List<RatedSymptom>,
    val datedWellbeingScores: List<DatedWellbeingScores>,
)