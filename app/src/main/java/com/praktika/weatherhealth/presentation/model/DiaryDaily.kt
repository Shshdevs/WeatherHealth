package com.praktika.weatherhealth.presentation.model

import com.praktika.weatherhealth.domain.enums.ActivityLevel
import com.praktika.weatherhealth.domain.enums.Symptom
import com.praktika.weatherhealth.domain.model.DiaryEntry
import com.praktika.weatherhealth.domain.extensions.monthStringRes
import com.praktika.weatherhealth.domain.extensions.stringRes
import kotlinx.datetime.LocalDate

data class DiaryDaily(
    val localDate: String, //2026-04-04
    val entries: List<DiaryEntry>,

    val averageWellbeingScore: Float,
    val averageActivityLevel: ActivityLevel,
    val averageStressScore: Float,
    val averageSleepQuality: Float,

    val averagePulse: Int?,

    val totalWaterLiters: Double,
    val totalCaffeineCups: Int,

    val medicationsTaken: Boolean,

    val symptoms: List<Symptom>,
) {
    private val DiaryDaily.date: LocalDate
        get() = LocalDate.parse(localDate)

    companion object {
        val DiaryDaily.day: Int get() = date.day
        val DiaryDaily.year: Int get() = date.year
        val DiaryDaily.weekDayRes: Int get() = date.dayOfWeek.stringRes()
        val DiaryDaily.monthStringRes: Int get() = date.monthStringRes()
    }
}