package com.praktika.weatherhealth.domain.model

import kotlinx.datetime.LocalDate
import kotlinx.datetime.number

data class DatedWellbeingScores(
    val date: LocalDate,
    val score: Float,
) {
    companion object {
        val DatedWellbeingScores.day: Int get() = date.day
        val DatedWellbeingScores.month: Int get() = date.month.number
    }
}