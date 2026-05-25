package com.praktika.weatherhealth.presentation.mappers

import com.praktika.weatherhealth.domain.model.CalendarDay
import com.praktika.weatherhealth.domain.extensions.getStringRes
import com.praktika.weatherhealth.domain.extensions.monthStringRes
import com.praktika.weatherhealth.presentation.model.CalendarDayUi

fun CalendarDay.toUi(): CalendarDayUi {
    return CalendarDayUi(
        date = date,
        weekStringRes = date.dayOfWeek.getStringRes(),
        dayNumber = date.day.toString(),
        isToday = isToday,
        isSelected = isSelected,
        isFuture = isFuture
    )
}