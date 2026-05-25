package com.praktika.weatherhealth.domain.model

import com.praktika.weatherhealth.domain.enums.RecommendationType
import com.praktika.weatherhealth.domain.enums.RiskLevel
import com.praktika.weatherhealth.domain.enums.RiskReason
import com.praktika.weatherhealth.domain.enums.Symptom
import com.praktika.weatherhealth.domain.extensions.monthStringRes
import com.praktika.weatherhealth.domain.extensions.stringRes
import kotlinx.datetime.LocalDate

data class Prediction(
    val forecastDate: String,
    val period: PredictionPeriod,
    val weather: Weather,
    val riskScore: Double,
    val riskLevel: RiskLevel,
    val riskReasons: List<RiskReason>,
    val predictedSymptoms: List<Symptom>,
    val recommendations: List<RecommendationType>,
) {
    private val Prediction.date: LocalDate
        get() = LocalDate.parse(forecastDate)

    companion object {
        val Prediction.day: Int get() = date.day
        val Prediction.year: Int get() = date.year
        val Prediction.monthRes: Int get() = date.monthStringRes()
        val Prediction.weekDayRes: Int get() = date.dayOfWeek.stringRes()
    }
}