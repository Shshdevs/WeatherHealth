package com.praktika.weatherhealth.data.mappers

import com.praktika.weatherhealth.domain.enums.ActivityLevel
import com.praktika.weatherhealth.domain.enums.ForecastDayType
import com.praktika.weatherhealth.domain.enums.MlModelStatus
import com.praktika.weatherhealth.domain.enums.RecommendationType
import com.praktika.weatherhealth.domain.enums.RiskLevel
import com.praktika.weatherhealth.domain.enums.RiskReason
import com.praktika.weatherhealth.domain.enums.Symptom
import com.praktika.weatherhealth.domain.enums.TimeOfDay
import com.praktika.weatherhealth.domain.enums.UserHealthCategory
import com.praktika.weatherhealth.domain.extensions.toEnumOrDefault
import com.praktika.weatherhealth.domain.extensions.toEnumOrNull

fun String.toForecastDayType(): ForecastDayType =
    toEnumOrDefault<ForecastDayType>(ForecastDayType.TOMORROW)

fun String.toRiskLevel(): RiskLevel =
    toEnumOrDefault(RiskLevel.LOW)

fun String.toActivityLevel(): ActivityLevel =
    toEnumOrDefault(ActivityLevel.MEDIUM)

fun String.toRecommendationTypeOrNull(): RecommendationType? =
    toEnumOrNull<RecommendationType>()

fun String.toTimeOfDay(): TimeOfDay =
    toEnumOrDefault(TimeOfDay.DAY)


fun String.toRiskReasonOrNull(): RiskReason? =
    toEnumOrNull<RiskReason>()


fun String.toSymptomOrNull(): Symptom? =
    toEnumOrNull<Symptom>()

fun String.toUserHealthCategory(): UserHealthCategory =
    toEnumOrDefault<UserHealthCategory>(UserHealthCategory.GENERAL)

fun String.toUserMlModelStatus(): MlModelStatus = toEnumOrDefault(MlModelStatus.NOT_TRAINED)