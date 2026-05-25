package com.praktika.weatherhealth.presentation.ui.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.enums.TimeOfDay
import com.praktika.weatherhealth.domain.model.PredictionPeriod
import com.praktika.weatherhealth.domain.extensions.toStringRes
import com.praktika.weatherhealth.presentation.ui.theme.dayColor
import com.praktika.weatherhealth.presentation.ui.theme.dayColorTint
import com.praktika.weatherhealth.presentation.ui.theme.nightColor
import com.praktika.weatherhealth.presentation.ui.theme.nightColorTint
import com.praktika.weatherhealth.presentation.ui.theme.onCardSecondaryText
import com.praktika.weatherhealth.presentation.ui.theme.onCardTitleText
import com.praktika.weatherhealth.presentation.ui.theme.sunriseColor
import com.praktika.weatherhealth.presentation.ui.theme.sunriseColorTint
import com.praktika.weatherhealth.presentation.ui.theme.sunsetColor
import com.praktika.weatherhealth.presentation.ui.theme.sunsetColorTint

@Composable
fun TimeOfDayItem(
    period: PredictionPeriod
) {
    val icon = when (period.timeOfDay) {
        TimeOfDay.MORNING -> R.drawable.eclipse
        TimeOfDay.DAY -> R.drawable.sun
        TimeOfDay.EVENING -> R.drawable.eclipse
        TimeOfDay.NIGHT -> R.drawable.moon
    }
    val iconTint = when (period.timeOfDay) {
        TimeOfDay.MORNING -> sunriseColorTint
        TimeOfDay.DAY -> dayColorTint
        TimeOfDay.EVENING -> sunsetColorTint
        TimeOfDay.NIGHT -> nightColorTint
    }
    val iconBackground = when (period.timeOfDay) {
        TimeOfDay.MORNING -> sunriseColor
        TimeOfDay.DAY -> dayColor
        TimeOfDay.EVENING -> sunsetColor
        TimeOfDay.NIGHT -> nightColor
    }

    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            painterResource(icon), null, modifier = Modifier
                .size(64.dp)
                .background(
                    iconBackground, CircleShape
                )
                .padding(13.dp), tint = iconTint
        )
        Spacer(Modifier.width(10.dp))
        Column {
            Text(
                stringResource(period.timeOfDay.toStringRes()),
                fontWeight = FontWeight.SemiBold,
                fontSize = 20.sp,
                color = onCardTitleText
            )
            Text(
                "${period.fromHour}:00–${period.toHour}:00",
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                color = onCardSecondaryText
            )
        }
    }
}
