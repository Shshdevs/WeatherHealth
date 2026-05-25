package com.praktika.weatherhealth.presentation.ui.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.model.CalendarDayUi
import com.praktika.weatherhealth.presentation.ui.theme.gray
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor

@Composable
fun DiaryCalendarDayItem(
    day: CalendarDayUi,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val contentColor = when {
        selected -> purpleMain
        else -> titleTextColor
    }
    Box(
        modifier = modifier
            .height(96.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(if (selected) purpleMain.copy(0.1f) else Color.Transparent)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .padding(2.dp)
                .fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(day.weekStringRes).first().uppercase(),
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = contentColor
            )

            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(if (selected) purpleMain else Color.Transparent)
                    .border(
                        width = 1.dp,
                        color = if (selected) Color.Transparent else gray,
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = day.dayNumber,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (selected) Color.White else contentColor
                )
            }


            Text(
                text = if (day.isToday) stringResource(R.string.day_today) else "",
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium,
                color = purpleMain
            )

            Spacer(Modifier.height(2.dp))

        }
    }
}