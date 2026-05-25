package com.praktika.weatherhealth.domain.model

import com.praktika.weatherhealth.domain.enums.TimeOfDay
import com.praktika.weatherhealth.domain.extensions.monthStringRes
import com.praktika.weatherhealth.domain.extensions.stringRes
import kotlinx.datetime.LocalDate

data class DiaryDateInfo(
    val localDate: String,
    val localTime: String,
    val hour: Int,
    val timeOfDay: TimeOfDay,
) {
    private val DiaryDateInfo.date: LocalDate
        get() = LocalDate.parse(localDate)

    companion object {
        val DiaryDateInfo.day : Int get()= date.day
        val DiaryDateInfo.year : Int get()= date.year
        val DiaryDateInfo.weekDayRes: Int get() = date.dayOfWeek.stringRes()
        val DiaryDateInfo.monthStringRes: Int get() = date.monthStringRes()
    }
}