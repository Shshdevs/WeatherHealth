package com.praktika.weatherhealth.presentation.ui.cards

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.enums.TimeOfDay
import com.praktika.weatherhealth.domain.extensions.toStringRes
import com.praktika.weatherhealth.domain.model.DiaryEntry
import com.praktika.weatherhealth.presentation.ui.components.FaceMood
import com.praktika.weatherhealth.presentation.ui.components.getDrawable
import com.praktika.weatherhealth.presentation.ui.components.toFaceMood
import com.praktika.weatherhealth.presentation.ui.widgets.ColumnedItem
import com.praktika.weatherhealth.presentation.ui.theme.dayColor
import com.praktika.weatherhealth.presentation.ui.theme.dayColorTint
import com.praktika.weatherhealth.presentation.ui.theme.gray
import com.praktika.weatherhealth.presentation.ui.theme.green
import com.praktika.weatherhealth.presentation.ui.theme.greenLight
import com.praktika.weatherhealth.presentation.ui.theme.nightColor
import com.praktika.weatherhealth.presentation.ui.theme.nightColorTint
import com.praktika.weatherhealth.presentation.ui.theme.red
import com.praktika.weatherhealth.presentation.ui.theme.redLight
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.sunriseColor
import com.praktika.weatherhealth.presentation.ui.theme.sunriseColorTint
import com.praktika.weatherhealth.presentation.ui.theme.sunsetColor
import com.praktika.weatherhealth.presentation.ui.theme.sunsetColorTint
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import com.praktika.weatherhealth.presentation.ui.widgets.IconChip
import com.praktika.weatherhealth.presentation.ui.widgets.ChipRow
import java.util.Locale

@Composable
fun DiaryEntryCardItem(diaryEntry: DiaryEntry, modifier: Modifier = Modifier) {
    val entryColor = when (diaryEntry.wellbeingScore.toFaceMood()) {
        FaceMood.VERY_BAD -> Color(255, 110, 117)
        FaceMood.BAD -> Color(255, 151, 80)
        FaceMood.NORMAL -> Color(255, 191, 65)
        FaceMood.GOOD -> Color(202, 147, 215)
        FaceMood.VERY_GOOD -> Color(165, 205, 135)
    }
    ElevatedCard(
        modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(whiteCardColor)
    ) {
        Column(Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Image(
                        painterResource(
                            diaryEntry.wellbeingScore.toFaceMood().getDrawable()
                        ),
                        "Daily mood",
                        modifier = Modifier
                            .size(42.dp)
                    )
                    Text(
                        "${diaryEntry.wellbeingScore}/10",
                        color = secondaryTextColor,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Spacer(Modifier.width(10.dp))

                Text(
                    diaryEntry.localTime,
                    color = titleTextColor,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(Modifier.weight(1f))
                Box(
                    Modifier
                        .background(
                            when (diaryEntry.timeOfDay) {
                                TimeOfDay.MORNING -> sunriseColor
                                TimeOfDay.DAY -> dayColor
                                TimeOfDay.EVENING -> sunsetColor
                                TimeOfDay.NIGHT -> nightColor
                            },
                            RoundedCornerShape(14.dp)
                        )
                        .padding(vertical = 8.dp, horizontal = 14.dp)
                ) {
                    Text(
                        stringResource(diaryEntry.timeOfDay.toStringRes()),
                        color = when (diaryEntry.timeOfDay) {
                            TimeOfDay.MORNING -> sunriseColorTint
                            TimeOfDay.DAY -> dayColorTint
                            TimeOfDay.EVENING -> sunsetColorTint
                            TimeOfDay.NIGHT -> nightColorTint
                        }
                    )
                }
            }
            Spacer(Modifier.height(10.dp))
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(2.dp)
                    .background(gray.copy(0.2f), CircleShape)
            )
            Spacer(Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                ColumnedItem(
                    stringResource(R.string.day_summary_stress),
                    "${diaryEntry.stressScore}/10",
                    entryColor
                )
                Box(
                    Modifier
                        .height(42.dp)
                        .width(2.dp)
                        .background(gray.copy(0.2f), CircleShape)
                )
                ColumnedItem(
                    stringResource(R.string.day_summary_activity),
                    stringResource(diaryEntry.activityLevel.toStringRes()),
                    entryColor
                )
                Box(
                    Modifier
                        .height(42.dp)
                        .width(2.dp)
                        .background(gray.copy(0.2f), CircleShape)
                )
                ColumnedItem(
                    stringResource(R.string.day_summary_pulse),
                    diaryEntry.pulse?.toString() ?:stringResource(R.string.undefined),
                    entryColor
                )
                Box(
                    Modifier
                        .height(42.dp)
                        .width(2.dp)
                        .background(gray.copy(0.2f), CircleShape)
                )
                ColumnedItem(
                    stringResource(R.string.day_summary_water),
                    String.format(
                        Locale.US,
                        "%.1f",
                        diaryEntry.waterLiters
                    ).replace(',', '.') + ' ' + stringResource(R.string.day_summary_l),
                    entryColor
                )
                Box(
                    Modifier
                        .height(42.dp)
                        .width(2.dp)
                        .background(gray.copy(0.2f), CircleShape)
                )
                ColumnedItem(
                    stringResource(R.string.day_summary_coffee),
                    diaryEntry.caffeineCups.toString(),
                    entryColor
                )
            }
            Spacer(Modifier.height(10.dp))

            Box(
                Modifier
                    .fillMaxWidth()
                    .height(2.dp)
                    .background(gray.copy(0.2f), CircleShape)
            )
            Spacer(Modifier.height(10.dp))
            ChipRow(
                diaryEntry.symptoms.map { stringResource(it.toStringRes()) },
                modifier = Modifier
            )
            Spacer(Modifier.height(10.dp))

            IconChip(
                icon = if (diaryEntry.medicationsTaken) R.drawable.save else R.drawable.cancel,
                text = stringResource(if (diaryEntry.medicationsTaken) R.string.medications_taken else R.string.medications_not_taken),
                modifier = Modifier,
                color = if (diaryEntry.medicationsTaken) green else red,
                backgroundColor = if (diaryEntry.medicationsTaken) greenLight else redLight
            )
        }
    }
}