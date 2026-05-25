package com.praktika.weatherhealth.presentation.model

import kotlinx.datetime.LocalDate

data class CalendarDayUi(
    val date: LocalDate,
    val weekStringRes: Int,
    val dayNumber: String,
    val isToday: Boolean,
    val isSelected: Boolean,
    val isFuture: Boolean
)