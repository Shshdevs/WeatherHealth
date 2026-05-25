package com.praktika.weatherhealth.presentation.model

import com.praktika.weatherhealth.domain.model.Prediction
import com.praktika.weatherhealth.domain.extensions.monthStringRes
import com.praktika.weatherhealth.domain.extensions.stringRes
import kotlinx.datetime.LocalDate

data class DailyPredictions(
    val forecastDate: String,
    val predictions: List<Prediction>
) {
    private val DailyPredictions.date: LocalDate
        get() = LocalDate.parse(forecastDate)

    companion object {
        val DailyPredictions.day : Int get()= date.day
        val DailyPredictions.year : Int get()= date.year
        val DailyPredictions.weekDayRes: Int get() = date.dayOfWeek.stringRes()
        val DailyPredictions.monthStringRes: Int get() = date.monthStringRes()
    }
}