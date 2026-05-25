package com.praktika.weatherhealth.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class UserStatsDto(
    val ratedRiskReasons: List<RatedRiskReasonsDto> = emptyList(),
    val symptomsRated: List<RatedSymptomDto> = emptyList(),
    val datedWellbeingScores: List<DatedWellbeingScoresDto> = emptyList(),
)

