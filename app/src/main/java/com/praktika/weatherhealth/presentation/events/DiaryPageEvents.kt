package com.praktika.weatherhealth.presentation.events

import com.praktika.weatherhealth.domain.model.DiaryEntry
import kotlinx.datetime.LocalDate

sealed class DiaryPageEvents {
    object OnPreviousWeekClick : DiaryPageEvents()
    object OnNextWeekClick : DiaryPageEvents()
    data class OnDateClick(val date: LocalDate) : DiaryPageEvents()
    data class OnNavigateDiaryEntry(val entry: DiaryEntry) : DiaryPageEvents()
    object OnNavigateCreateEntry : DiaryPageEvents()
    object OnRetry : DiaryPageEvents()

}