package com.praktika.weatherhealth.domain.extensions

import androidx.annotation.StringRes
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.enums.ActivityLevel
import com.praktika.weatherhealth.domain.enums.ForecastDayType
import com.praktika.weatherhealth.domain.enums.RecommendationType
import com.praktika.weatherhealth.domain.enums.RiskLevel
import com.praktika.weatherhealth.domain.enums.RiskReason
import com.praktika.weatherhealth.domain.enums.Symptom
import com.praktika.weatherhealth.domain.enums.TimeOfDay
import com.praktika.weatherhealth.domain.enums.UserHealthCategory
import kotlinx.datetime.DayOfWeek

@StringRes
fun DayOfWeek.getStringRes(): Int {
    return when (this) {
        DayOfWeek.MONDAY -> R.string.week_monday
        DayOfWeek.TUESDAY -> R.string.week_tuesday
        DayOfWeek.WEDNESDAY -> R.string.week_wednesday
        DayOfWeek.THURSDAY -> R.string.week_thursday
        DayOfWeek.FRIDAY -> R.string.week_friday
        DayOfWeek.SATURDAY -> R.string.week_saturday
        DayOfWeek.SUNDAY -> R.string.week_sunday
    }
}
@StringRes
fun ForecastDayType.toStringRes(): Int = when(this){
    ForecastDayType.TODAY -> R.string.notification_today
    ForecastDayType.TOMORROW -> R.string.notification_tomorrow
}
@StringRes
fun ActivityLevel.toStringRes(): Int = when (this) {
    ActivityLevel.NONE -> R.string.activity_level_none
    ActivityLevel.LOW -> R.string.activity_level_low
    ActivityLevel.MEDIUM -> R.string.activity_level_medium
    ActivityLevel.HIGH -> R.string.activity_level_high
    ActivityLevel.VERY_ACTIVE -> R.string.activity_level_very_high
}
@StringRes
fun RiskLevel.toStringRes(): Int = when (this) {
    RiskLevel.LOW -> R.string.risk_level_low
    RiskLevel.MEDIUM -> R.string.risk_level_medium
    RiskLevel.HIGH -> R.string.risk_level_high
}

@StringRes
fun TimeOfDay.toStringRes(): Int = when (this) {
    TimeOfDay.MORNING -> R.string.time_of_day_morning
    TimeOfDay.DAY -> R.string.time_of_day_day
    TimeOfDay.EVENING -> R.string.time_of_day_evening
    TimeOfDay.NIGHT -> R.string.time_of_day_night
}

@StringRes
fun Symptom.toStringRes(): Int = when (this) {
    Symptom.HEADACHE -> R.string.symptom_headache
    Symptom.MIGRAINE -> R.string.symptom_migraine
    Symptom.DIZZINESS -> R.string.symptom_dizziness
    Symptom.WEAKNESS -> R.string.symptom_weakness
    Symptom.FATIGUE -> R.string.symptom_fatigue
    Symptom.JOINT_PAIN -> R.string.symptom_joint_pain
    Symptom.BACK_PAIN -> R.string.symptom_back_pain
    Symptom.HEART_PALPITATION -> R.string.symptom_heart_palpitation
    Symptom.PRESSURE_SPIKE -> R.string.symptom_pressure_spike
    Symptom.LOW_PRESSURE -> R.string.symptom_low_pressure
    Symptom.IRRITABILITY -> R.string.symptom_irritability
    Symptom.ANXIETY -> R.string.symptom_anxiety
    Symptom.INSOMNIA -> R.string.symptom_insomnia
    Symptom.DROWSINESS -> R.string.symptom_drowsiness
    Symptom.NAUSEA -> R.string.symptom_nausea
    Symptom.BREATHING_DISCOMFORT -> R.string.symptom_breathing_discomfort
}

@StringRes
fun RiskReason.toStringRes(): Int = when (this) {
    RiskReason.PRESSURE_RISE -> R.string.risk_reason_pressure_rise
    RiskReason.PRESSURE_DROP -> R.string.risk_reason_pressure_drop
    RiskReason.PRESSURE_SWING -> R.string.risk_reason_pressure_swing

    RiskReason.TEMPERATURE_RISE -> R.string.risk_reason_temperature_rise
    RiskReason.TEMPERATURE_DROP -> R.string.risk_reason_temperature_drop
    RiskReason.TEMPERATURE_SWING -> R.string.risk_reason_temperature_swing

    RiskReason.HIGH_HUMIDITY -> R.string.risk_reason_high_humidity
    RiskReason.LOW_HUMIDITY -> R.string.risk_reason_low_humidity

    RiskReason.STRONG_WIND -> R.string.risk_reason_strong_wind
    RiskReason.PRECIPITATION -> R.string.risk_reason_precipitation
    RiskReason.THUNDERSTORM -> R.string.risk_reason_thunderstorm

    RiskReason.GEOMAGNETIC_STORM -> R.string.risk_reason_geomagnetic_storm

    RiskReason.LOW_SUNLIGHT -> R.string.risk_reason_low_sunlight
    RiskReason.HEAT_STRESS -> R.string.risk_reason_heat_stress
    RiskReason.COLD_STRESS -> R.string.risk_reason_cold_stress
    RiskReason.HIGH_POLLEN -> R.string.risk_reason_high_pollen
}

@StringRes
fun RecommendationType.toStringRes(): Int = when (this) {
    RecommendationType.DRINK_WATER -> R.string.recommendation_drink_water
    RecommendationType.REDUCE_PHYSICAL_ACTIVITY -> R.string.recommendation_reduce_physical_activity
    RecommendationType.AVOID_STRESS -> R.string.recommendation_avoid_stress
    RecommendationType.REST_MORE -> R.string.recommendation_rest_more
    RecommendationType.SLEEP_EARLIER -> R.string.recommendation_sleep_earlier

    RecommendationType.MONITOR_BLOOD_PRESSURE -> R.string.recommendation_monitor_blood_pressure
    RecommendationType.AVOID_OVERHEATING -> R.string.recommendation_avoid_overheating
    RecommendationType.KEEP_WARM -> R.string.recommendation_keep_warm
    RecommendationType.VENTILATE_ROOM -> R.string.recommendation_ventilate_room

    RecommendationType.PREPARE_MEDICATION_BY_DOCTOR -> R.string.recommendation_prepare_medication_by_doctor
    RecommendationType.AVOID_LONG_WALKS -> R.string.recommendation_avoid_long_walks
    RecommendationType.LIMIT_CAFFEINE -> R.string.recommendation_limit_caffeine
    RecommendationType.PROTECT_FROM_WIND -> R.string.recommendation_protect_from_wind
    RecommendationType.CHECK_POLLEN_EXPOSURE -> R.string.recommendation_check_pollen_exposure
    RecommendationType.USE_BREATHING_PRACTICES -> R.string.recommendation_use_breathing_practices
}

@StringRes
fun UserHealthCategory.toStringRes(): Int = when (this) {
    UserHealthCategory.HYPOTONIC -> R.string.health_category_hypotonic
    UserHealthCategory.HYPERTONIC -> R.string.health_category_hypertonic
    UserHealthCategory.JOINT_DISEASE -> R.string.health_category_joint_disease
    UserHealthCategory.MIGRAINE -> R.string.health_category_migraine
    UserHealthCategory.GENERAL -> R.string.health_category_general
}