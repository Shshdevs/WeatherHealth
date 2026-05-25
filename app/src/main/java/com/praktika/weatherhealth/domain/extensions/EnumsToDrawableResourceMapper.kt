package com.praktika.weatherhealth.domain.extensions

import com.praktika.weatherhealth.domain.enums.Symptom
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.enums.RecommendationType
import com.praktika.weatherhealth.domain.enums.RiskReason

fun Symptom.getDrawable(): Int{
    return when(this){
        Symptom.HEADACHE -> R.drawable.headache
        Symptom.MIGRAINE -> R.drawable.headache
        Symptom.DIZZINESS -> R.drawable.dizzy
        Symptom.WEAKNESS -> R.drawable.battery_quarter
        Symptom.FATIGUE -> R.drawable.fatigue
        Symptom.JOINT_PAIN -> R.drawable.joint_pain
        Symptom.BACK_PAIN -> R.drawable.back_pain
        Symptom.HEART_PALPITATION -> R.drawable.heart_pulse
        Symptom.PRESSURE_SPIKE -> R.drawable.pressure
        Symptom.LOW_PRESSURE -> R.drawable.pressure
        Symptom.IRRITABILITY -> R.drawable.irritated
        Symptom.ANXIETY -> R.drawable.stress
        Symptom.INSOMNIA -> R.drawable.insomnia
        Symptom.DROWSINESS -> R.drawable.dizzy
        Symptom.NAUSEA -> R.drawable.nausea
        Symptom.BREATHING_DISCOMFORT -> R.drawable.breathe
    }
}

fun RiskReason.getDrawable(): Int{
    return when(this){
        RiskReason.PRESSURE_RISE -> R.drawable.pressure
        RiskReason.PRESSURE_DROP -> R.drawable.pressure
        RiskReason.PRESSURE_SWING -> R.drawable.pressure
        RiskReason.TEMPERATURE_RISE -> R.drawable.heat
        RiskReason.TEMPERATURE_DROP -> R.drawable.cold
        RiskReason.TEMPERATURE_SWING -> R.drawable.temperature
        RiskReason.HIGH_HUMIDITY -> R.drawable.raindrops
        RiskReason.LOW_HUMIDITY -> R.drawable.raindrops
        RiskReason.STRONG_WIND -> R.drawable.wind
        RiskReason.PRECIPITATION -> R.drawable.rain
        RiskReason.THUNDERSTORM -> R.drawable.thunder
        RiskReason.GEOMAGNETIC_STORM -> R.drawable.magnet
        RiskReason.LOW_SUNLIGHT -> R.drawable.eclipse
        RiskReason.HEAT_STRESS -> R.drawable.heat
        RiskReason.COLD_STRESS -> R.drawable.cold
        RiskReason.HIGH_POLLEN -> R.drawable.daisy
    }
}


fun RecommendationType.getDrawable():Int{
    return when(this){
        RecommendationType.DRINK_WATER -> R.drawable.water_glass
        RecommendationType.REDUCE_PHYSICAL_ACTIVITY -> R.drawable.activity
        RecommendationType.AVOID_STRESS -> R.drawable.stress
        RecommendationType.REST_MORE -> R.drawable.sleep
        RecommendationType.SLEEP_EARLIER -> R.drawable.sleep
        RecommendationType.MONITOR_BLOOD_PRESSURE -> R.drawable.blood
        RecommendationType.AVOID_OVERHEATING -> R.drawable.heat
        RecommendationType.KEEP_WARM -> R.drawable.warm
        RecommendationType.VENTILATE_ROOM -> R.drawable.ventilate
        RecommendationType.PREPARE_MEDICATION_BY_DOCTOR -> R.drawable.pills
        RecommendationType.AVOID_LONG_WALKS -> R.drawable.walking
        RecommendationType.LIMIT_CAFFEINE -> R.drawable.coffee
        RecommendationType.PROTECT_FROM_WIND -> R.drawable.wind
        RecommendationType.CHECK_POLLEN_EXPOSURE -> R.drawable.daisy
        RecommendationType.USE_BREATHING_PRACTICES -> R.drawable.breathe
    }
}