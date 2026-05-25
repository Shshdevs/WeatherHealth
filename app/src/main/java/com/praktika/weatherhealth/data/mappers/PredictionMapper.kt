package com.praktika.weatherhealth.data.mappers

import com.praktika.weatherhealth.data.dto.PredictionDto
import com.praktika.weatherhealth.domain.model.Prediction

fun PredictionDto.toDomain(): Prediction {
    return Prediction(
        forecastDate = forecastDate,
        period = period.toDomain(),
        riskScore = riskScore,
        riskLevel = riskLevel.toRiskLevel(),
        riskReasons = riskReasons.mapNotNull { it.toRiskReasonOrNull() },
        predictedSymptoms = predictedSymptoms.mapNotNull { it.toSymptomOrNull() },
        recommendations = recommendations.mapNotNull { it.toRecommendationTypeOrNull() },
        weather = weather.toDomain()
    )
}

fun Prediction.toDto(): PredictionDto {
    return PredictionDto(
        forecastDate = forecastDate,
        period = period.toDto(),
        riskScore = riskScore,
        riskLevel = riskLevel.name,
        riskReasons = riskReasons.map { it.name },
        predictedSymptoms = predictedSymptoms.map { it.name },
        recommendations = recommendations.map { it.name },
        weather = weather.toDto()
    )
}
