package com.praktika.weatherhealth.presentation.ui.components

import androidx.compose.foundation.background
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
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalLocale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.presentation.model.WellbeingChartPoint
import com.praktika.weatherhealth.presentation.ui.custom.WellBeingLineChart
import com.praktika.weatherhealth.presentation.ui.theme.purple
import com.praktika.weatherhealth.presentation.ui.theme.purpleLight
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import com.praktika.weatherhealth.presentation.ui.widgets.ChartXAxisLabels

@Composable
fun WellbeingChartCardComponent(
    points: List<WellbeingChartPoint>,
    periodDays: Int,
    modifier: Modifier = Modifier,
) {
    val average = if (points.isNotEmpty()) {
        points.map { it.score }.average()
    } else {
        0.0
    }

    ElevatedCard(
        modifier = modifier,
        colors = CardDefaults.elevatedCardColors(whiteCardColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
            ) {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(purpleLight),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        painterResource(R.drawable.chart),
                        null,
                        tint = purpleMain,
                        modifier = Modifier.size(28.dp),
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(
                    modifier = Modifier.weight(1f),
                ) {
                    Text(
                        text = stringResource(R.string.stat_wellbeing_chart),
                        color = titleTextColor,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = stringResource(
                                when (periodDays) {
                                    7 -> R.string.stat_average_7_days
                                    else -> R.string.stat_average_30_days
                                }
                            ),
                            color = secondaryTextColor,
                            fontSize = 14.sp,
                        )

                        Text(
                            text = String.format(
                                LocalLocale.current.platformLocale,
                                "%.1f",
                                average
                            ),
                            color = purpleMain,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                }

                Icon(
                    painterResource(R.drawable.info),
                    "Info",
                    tint = purple,
                    modifier = Modifier.size(24.dp),
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            WellBeingLineChart(
                points = points,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(132.dp),
            )

            Spacer(modifier = Modifier.height(8.dp))

            ChartXAxisLabels(
                points = points,
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = stringResource(
                    when {
                        average <= 0.0 -> R.string.stat_average_0
                        average < 4.0 -> R.string.stat_average_4
                        average < 6.5 -> R.string.stat_average_6
                        average < 8.0 -> R.string.stat_average_8
                        else -> R.string.stat_average_else
                    }
                ),
                color = secondaryTextColor,
                fontSize = 15.sp,
                lineHeight = 20.sp,
            )
        }
    }
}