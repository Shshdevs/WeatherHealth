package com.praktika.weatherhealth.presentation.ui.components

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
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
import com.praktika.weatherhealth.presentation.model.DiaryDaily
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import kotlin.math.roundToInt

@SuppressLint("DefaultLocale")
@Composable
fun DaySummaryComponent(diaryDaily: DiaryDaily, modifier: Modifier = Modifier) {
    ElevatedCard(
        modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(whiteCardColor)
    ) {
        Row(Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Image(
                    painterResource(
                        diaryDaily.averageWellbeingScore.roundToInt().toFaceMood().getDrawable()
                    ),
                    "Daily mood",
                    modifier = Modifier
                        .size(42.dp)
                )
                Text(
                    String.format("%.1f", diaryDaily.averageWellbeingScore)
                        .replace(',', '.') + "/10",
                    color = secondaryTextColor,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Spacer(Modifier.width(10.dp))
            Column {
                Text(
                    stringResource(R.string.day_summary),
                    color = titleTextColor,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    arrayOf(
                        stringResource(R.string.day_summary_stress) + ' ' + String.format(
                            "%.1f",
                            diaryDaily.averageStressScore
                        ).replace(',', '.'),
                        stringResource(R.string.day_summary_water) + ' ' + String.format(
                            "%.1f",
                            diaryDaily.totalWaterLiters
                        ).replace(',', '.') + ' ' + stringResource(R.string.day_summary_l),
                        stringResource(R.string.day_summary_coffee) + ' ' + diaryDaily.totalCaffeineCups
                    ).joinToString(" • "),
                    color = secondaryTextColor,
                    fontSize = 14.sp,
                )
            }

        }

    }
}