package com.praktika.weatherhealth.presentation.model

import com.praktika.weatherhealth.domain.state.UiState
import kotlinx.datetime.LocalDate

data class DiaryPageUiModel(
    val diariesDaily: UiState<List<DiaryDaily>> = UiState.Loading,
    val selectedDiaryDaily: DiaryDaily? = null,
    val weekDays: List<CalendarDayUi> = emptyList(),
    val visibleWeekStartDate: LocalDate,
    val selectedDate: LocalDate,
)