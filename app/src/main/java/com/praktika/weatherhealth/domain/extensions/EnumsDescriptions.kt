package com.praktika.weatherhealth.domain.extensions

import com.praktika.weatherhealth.domain.enums.RiskReason
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.enums.RecommendationType

fun RiskReason.getDescription(): Int {
    return when (this) {
        RiskReason.PRESSURE_RISE ->
            R.string.risk_reason_desc_pressure_rise

        RiskReason.PRESSURE_DROP ->
            R.string.risk_reason_desc_pressure_drop

        RiskReason.PRESSURE_SWING ->
            R.string.risk_reason_desc_pressure_swing

        RiskReason.TEMPERATURE_RISE ->
            R.string.risk_reason_desc_temperature_rise

        RiskReason.TEMPERATURE_DROP ->
            R.string.risk_reason_desc_temperature_drop

        RiskReason.TEMPERATURE_SWING ->
            R.string.risk_reason_desc_temperature_swing

        RiskReason.HIGH_HUMIDITY ->
            R.string.risk_reason_desc_high_humidity

        RiskReason.LOW_HUMIDITY ->
            R.string.risk_reason_desc_low_humidity

        RiskReason.STRONG_WIND ->
            R.string.risk_reason_desc_strong_wind

        RiskReason.PRECIPITATION ->
            R.string.risk_reason_desc_precipitation

        RiskReason.THUNDERSTORM ->
            R.string.risk_reason_desc_thunderstorm

        RiskReason.GEOMAGNETIC_STORM ->
            R.string.risk_reason_desc_geomagnetic_storm

        RiskReason.LOW_SUNLIGHT ->
            R.string.risk_reason_desc_low_sunlight

        RiskReason.HEAT_STRESS ->
            R.string.risk_reason_desc_heat_stress

        RiskReason.COLD_STRESS ->
            R.string.risk_reason_desc_cold_stress

        RiskReason.HIGH_POLLEN ->
            R.string.risk_reason_desc_high_pollen
    }
}

fun RecommendationType.getDescription(): Int {
    return when (this) {
        RecommendationType.DRINK_WATER ->
            R.string.recommendation_desc_drink_water

        RecommendationType.REDUCE_PHYSICAL_ACTIVITY ->
            R.string.recommendation_desc_reduce_physical_activity

        RecommendationType.AVOID_STRESS ->
            R.string.recommendation_desc_avoid_stress

        RecommendationType.REST_MORE ->
            R.string.recommendation_desc_rest_more

        RecommendationType.SLEEP_EARLIER ->
            R.string.recommendation_desc_sleep_earlier

        RecommendationType.MONITOR_BLOOD_PRESSURE ->
            R.string.recommendation_desc_monitor_blood_pressure

        RecommendationType.AVOID_OVERHEATING ->
            R.string.recommendation_desc_avoid_overheating

        RecommendationType.KEEP_WARM ->
            R.string.recommendation_desc_keep_warm

        RecommendationType.VENTILATE_ROOM ->
            R.string.recommendation_desc_ventilate_room

        RecommendationType.PREPARE_MEDICATION_BY_DOCTOR ->
            R.string.recommendation_desc_prepare_medication_by_doctor

        RecommendationType.AVOID_LONG_WALKS ->
            R.string.recommendation_desc_avoid_long_walks

        RecommendationType.LIMIT_CAFFEINE ->
            R.string.recommendation_desc_limit_caffeine

        RecommendationType.PROTECT_FROM_WIND ->
            R.string.recommendation_desc_protect_from_wind

        RecommendationType.CHECK_POLLEN_EXPOSURE ->
            R.string.recommendation_desc_check_pollen_exposure

        RecommendationType.USE_BREATHING_PRACTICES ->
            R.string.recommendation_desc_use_breathing_practices
    }
}