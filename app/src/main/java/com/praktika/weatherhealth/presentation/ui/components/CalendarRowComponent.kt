package com.praktika.weatherhealth.presentation.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.events.DiaryPageEvents
import com.praktika.weatherhealth.presentation.model.CalendarDayUi
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import com.praktika.weatherhealth.presentation.ui.widgets.DiaryWeekCalendar
import kotlinx.datetime.LocalDate

@Composable
fun CalendarRowComponent(
    weekDays: List<CalendarDayUi>,
    onPreviousWeek: () -> Unit,
    onDateClick:(LocalDate) -> Unit,
    onNextWeek: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ElevatedCard(
        modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(whiteCardColor)
    ) {
        Row(Modifier.padding(0.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(
                onClick = onPreviousWeek,
                colors = IconButtonDefaults.iconButtonColors(
                    Transparent,
                    titleTextColor
                )
            ) {
                Icon(
                    painterResource(R.drawable.next),
                    "Prev Week",
                    modifier = Modifier.rotate(180f)
                )
            }
            DiaryWeekCalendar(
                weekDays,
                onDateClick,
                modifier = Modifier.weight(1f)
            )

            IconButton(
                onClick = onNextWeek,
                colors = IconButtonDefaults.iconButtonColors(
                    Transparent,
                    titleTextColor
                )
            ) {
                Icon(painterResource(R.drawable.next), "Next Week")
            }
        }
    }
}