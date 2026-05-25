package com.praktika.weatherhealth.presentation.ui.widgets

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.praktika.weatherhealth.presentation.model.CalendarDayUi
import kotlinx.datetime.LocalDate

@Composable
fun DiaryWeekCalendar(
    days: List<CalendarDayUi>,
    onDateClick: (LocalDate) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        days.forEach { day ->
            DiaryCalendarDayItem(
                day = day,
                selected = day.isSelected,
                onClick = { onDateClick(day.date) }
            )
        }
    }
}