package com.praktika.weatherhealth.domain.usecases.datetime

import com.praktika.weatherhealth.domain.model.CalendarDay
import com.praktika.weatherhealth.domain.repository.DateTimeRepository
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.plus

class GetDiaryWeekUseCase(
    private val dateTimeRepository: DateTimeRepository
) {
    operator fun invoke(
        visibleWeekStartDate: LocalDate,
        selectedDate: LocalDate
    ): List<CalendarDay> {
        val today = dateTimeRepository.today()

        return (0..6).map { index ->
            val date = visibleWeekStartDate.plus(index, DateTimeUnit.DAY)

            CalendarDay(
                date = date,
                isToday = date == today,
                isSelected = date == selectedDate,
                isFuture = date > today
            )
        }
    }
}