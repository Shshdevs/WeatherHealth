package com.praktika.weatherhealth.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class PredictionDto(
    val forecastDate: String,
    val period: PredictionPeriodDto,
    val weather: WeatherDto,
    val riskScore: Double,
    val riskLevel: String,
    val riskReasons: List<String>,
    val predictedSymptoms: List<String>,
    val recommendations: List<String>
)