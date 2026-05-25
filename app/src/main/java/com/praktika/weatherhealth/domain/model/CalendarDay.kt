package com.praktika.weatherhealth.domain.model

import kotlinx.datetime.LocalDate

data class CalendarDay(
    val date: LocalDate,
    val isToday: Boolean,
    val isSelected: Boolean,
    val isFuture: Boolean
)