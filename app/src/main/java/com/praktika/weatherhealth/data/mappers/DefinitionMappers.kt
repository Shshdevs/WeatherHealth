package com.praktika.weatherhealth.data.mappers

import androidx.annotation.StringRes
import com.praktika.weatherhealth.R

@StringRes
fun String.riskLevelToStringResource(): Int {
    return when (this) {
        "LOW" -> R.string.risk_level_low
        "MEDIUM" -> R.string.risk_level_medium
        "HIGH" -> R.string.risk_level_high
        else -> R.string.unknown_value
    }
}


@StringRes
fun String.timeOfDayToStringResource(): Int {
    return when (this) {
        "MORNING" -> R.string.time_of_day_morning
        "DAY" -> R.string.time_of_day_day
        "EVENING" -> R.string.time_of_day_evening
        "NIGHT" -> R.string.time_of_day_night
        else -> R.string.unknown_value
    }
}

@StringRes
fun String.symptomToStringResource(): Int {
    return when (this) {
        "HEADACHE" -> R.string.symptom_headache
        "MIGRAINE" -> R.string.symptom_migraine
        "DIZZINESS" -> R.string.symptom_dizziness
        "WEAKNESS" -> R.string.symptom_weakness
        "FATIGUE" -> R.string.symptom_fatigue
        "JOINT_PAIN" -> R.string.symptom_joint_pain
        "BACK_PAIN" -> R.string.symptom_back_pain
        "HEART_PALPITATION" -> R.string.symptom_heart_palpitation
        "PRESSURE_SPIKE" -> R.string.symptom_pressure_spike
        "LOW_PRESSURE" -> R.string.symptom_low_pressure
        "IRRITABILITY" -> R.string.symptom_irritability
        "ANXIETY" -> R.string.symptom_anxiety
        "INSOMNIA" -> R.string.symptom_insomnia
        "DROWSINESS" -> R.string.symptom_drowsiness
        "NAUSEA" -> R.string.symptom_nausea
        "BREATHING_DISCOMFORT" -> R.string.symptom_breathing_discomfort
        else -> R.string.unknown_value
    }
}

@StringRes
fun String.riskReasonToStringResource(): Int {
    return when (this) {
        "PRESSURE_DROP" -> R.string.risk_reason_pressure_drop
        "PRESSURE_RISE" -> R.string.risk_reason_pressure_rise
        "PRESSURE_SWING" -> R.string.risk_reason_pressure_swing

        "TEMPERATURE_DROP" -> R.string.risk_reason_temperature_drop
        "TEMPERATURE_RISE" -> R.string.risk_reason_temperature_rise
        "TEMPERATURE_SWING" -> R.string.risk_reason_temperature_swing

        "HIGH_HUMIDITY" -> R.string.risk_reason_high_humidity
        "LOW_HUMIDITY" -> R.string.risk_reason_low_humidity

        "STRONG_WIND" -> R.string.risk_reason_strong_wind
        "PRECIPITATION" -> R.string.risk_reason_precipitation
        "THUNDERSTORM" -> R.string.risk_reason_thunderstorm

        "GEOMAGNETIC_STORM" -> R.string.risk_reason_geomagnetic_storm

        "LOW_SUNLIGHT" -> R.string.risk_reason_low_sunlight
        "HEAT_STRESS" -> R.string.risk_reason_heat_stress
        "COLD_STRESS" -> R.string.risk_reason_cold_stress

        "HIGH_POLLEN" -> R.string.risk_reason_high_pollen

        else -> R.string.unknown_value
    }
}

@StringRes
fun String.userHealthCategoryToStringResource(): Int {
    return when (this) {
        "HYPOTONIC" -> R.string.health_category_hypotonic
        "HYPERTONIC" -> R.string.health_category_hypertonic
        "JOINT_DISEASE" -> R.string.health_category_joint_disease
        "MIGRAINE" -> R.string.health_category_migraine
        "GENERAL" -> R.string.health_category_general
        else -> R.string.unknown_value
    }
}
