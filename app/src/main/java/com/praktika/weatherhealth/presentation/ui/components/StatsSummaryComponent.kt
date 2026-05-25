package com.praktika.weatherhealth.presentation.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.extensions.getDrawable
import com.praktika.weatherhealth.domain.extensions.toStringRes
import com.praktika.weatherhealth.domain.model.RatedRiskReason
import com.praktika.weatherhealth.domain.model.RatedSymptom
import com.praktika.weatherhealth.presentation.ui.theme.gray
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import com.praktika.weatherhealth.presentation.ui.widgets.InfoChip

@Composable
fun StatsSummaryComponent(
    averageWellbeing: Double,
    entriesCount: Int,
    mainRiskReasons: RatedRiskReason?,
    regularSymptom: RatedSymptom?,
    modifier: Modifier,
) {
    ElevatedCard(
        modifier = modifier, colors = CardDefaults.elevatedCardColors(whiteCardColor)
    ) {
        Column(
            Modifier.padding(vertical = 20.dp, horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(CircleShape)
                        .background(purpleMain.copy(0.1f)), contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.pie_chart),
                        contentDescription = stringResource(R.string.stats_period_summary),
                        modifier = Modifier.size(28.dp),
                        colorFilter = ColorFilter.tint(purpleMain)
                    )
                }
                Spacer(Modifier.width(5.dp))
                Column {
                    Text(
                        stringResource(R.string.stats_period_summary),
                        color = titleTextColor,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(5.dp))
                    Text(
                        stringResource(R.string.stats_period_summary_desc),
                        color = secondaryTextColor,
                        fontSize = 14.sp,
                    )
                }
            }
            FlowRow(
                verticalArrangement = Arrangement.spacedBy(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                maxItemsInEachRow = 2,
                maxLines = 2
            ) {
                InfoChip(
                    icon = R.drawable.smile_beam,
                    title = stringResource(R.string.stats_wellbeing),
                    value = String.format(Locale.current.platformLocale, "%.1f", averageWellbeing),
                    modifier = Modifier
                        .weight(1f)
                        .border(BorderStroke(2.dp, gray.copy(0.2f)), RoundedCornerShape(10.dp)),
                    containerColor = whiteCardColor,
                    color = purpleMain
                )
                InfoChip(
                    icon = R.drawable.diary,
                    title = stringResource(R.string.stats_entries),
                    value = entriesCount.toString(),
                    modifier = Modifier
                        .weight(1f)
                        .border(BorderStroke(2.dp, gray.copy(0.2f)), RoundedCornerShape(10.dp)),
                    containerColor = whiteCardColor,
                    color = purpleMain
                )
                InfoChip(
                    icon = mainRiskReasons?.riskReason?.getDrawable() ?: R.drawable.question,
                    title = stringResource(R.string.stats_main_trigger),
                    value = stringResource(
                        mainRiskReasons?.riskReason?.toStringRes() ?: R.string.undefined
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .border(BorderStroke(2.dp, gray.copy(0.2f)), RoundedCornerShape(10.dp)),
                    containerColor = whiteCardColor,
                    color = purpleMain
                )
                InfoChip(
                    icon = regularSymptom?.symptom?.getDrawable() ?: R.drawable.question,
                    title = stringResource(R.string.stats_often_symptom),
                    value = stringResource(
                        regularSymptom?.symptom?.toStringRes() ?: R.string.undefined
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .border(BorderStroke(2.dp, gray.copy(0.2f)), RoundedCornerShape(10.dp)),
                    containerColor = whiteCardColor,
                    color = purpleMain
                )
            }
        }

    }
}