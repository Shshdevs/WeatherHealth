package com.praktika.weatherhealth.presentation.mappers

import android.util.Log
import com.praktika.weatherhealth.domain.enums.ActivityLevel
import com.praktika.weatherhealth.domain.model.DiaryEntry
import com.praktika.weatherhealth.domain.extensions.toActivityLevel
import com.praktika.weatherhealth.domain.extensions.toScore
import com.praktika.weatherhealth.presentation.model.DiaryDaily
import kotlin.math.roundToInt

fun List<DiaryEntry>.mapDiaryDaily(): List<DiaryDaily> {


    val grouped = this.groupBy { it.localDate }

    return grouped.map { (date, entries) ->
        val sorted = entries.sortedBy { it.localTime }
        val pulses = entries.mapNotNull { it.pulse }

        DiaryDaily(
            localDate = date,
            entries = sorted,
            averageWellbeingScore = entries.map { it.wellbeingScore }.average().toFloat(),
            averageActivityLevel =
                if (entries.map { it.activityLevel }.isNotEmpty())
                    entries.map { it.activityLevel.toScore() }
                        .average()
                        .roundToInt()
                        .toActivityLevel()
                else ActivityLevel.NONE,
            averageStressScore = entries.map { it.stressScore }.average().toFloat(),
            averageSleepQuality = entries.map { it.sleepHours }.average().toFloat(),

            averagePulse = if (pulses.isNotEmpty()) {
                pulses.average().toInt()
            } else null,

            totalWaterLiters = entries.maxOf { it.waterLiters.toDouble() },
            totalCaffeineCups = entries.maxOf { it.caffeineCups },

            medicationsTaken = entries.any { it.medicationsTaken },

            symptoms = entries.flatMap { it.symptoms }
                .distinct()
        )
    }
}