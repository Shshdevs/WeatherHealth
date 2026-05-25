package com.praktika.weatherhealth.presentation.ui.components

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
import androidx.compose.material3.Badge
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.extensions.getDrawable
import com.praktika.weatherhealth.domain.extensions.toStringRes
import com.praktika.weatherhealth.domain.model.RatedRiskReason
import com.praktika.weatherhealth.presentation.ui.theme.green
import com.praktika.weatherhealth.presentation.ui.theme.greenLight
import com.praktika.weatherhealth.presentation.ui.theme.onCardTitleText
import com.praktika.weatherhealth.presentation.ui.theme.orange
import com.praktika.weatherhealth.presentation.ui.theme.orangeLight
import com.praktika.weatherhealth.presentation.ui.theme.purpleLight
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import com.praktika.weatherhealth.presentation.ui.widgets.Chip

@Composable
fun PersonalTriggersComponent(
    ratedRiskReasons: List<RatedRiskReason>,
    modifier: Modifier = Modifier,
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
                        painter = painterResource(R.drawable.trigger),
                        contentDescription = stringResource(R.string.stats_personal_triggers),
                        modifier = Modifier.size(28.dp),
                        colorFilter = ColorFilter.tint(purpleMain)
                    )
                }
                Spacer(Modifier.width(5.dp))
                Column {
                    Text(
                        stringResource(R.string.stats_personal_triggers),
                        color = titleTextColor,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(5.dp))
                    Text(
                        stringResource(R.string.stats_personal_triggers_desc),
                        color = secondaryTextColor,
                        fontSize = 14.sp,
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                ratedRiskReasons.sortedByDescending { riskReason -> riskReason.count }.take(5)
                    .forEachIndexed { index, riskReason ->
                        RatedRiskReasonItem(
                            riskReason,
                            index + 1,
                            modifier = Modifier.scale(1.05f)
                        )
                    }
            }

        }
    }
}

@Composable
private fun RatedRiskReasonItem(
    ratedRiskReason: RatedRiskReason,
    place: Int,
    modifier: Modifier = Modifier,
) {
    val colorAccent = when (place) {
        1 -> orange
        in 2..3 -> purpleMain
        else -> green
    }
    val colorBackground = when (place) {
        1 -> orangeLight
        in 2..3 -> purpleLight
        else -> greenLight
    }
    Row(
        modifier
            .fillMaxWidth()
            .background(whiteCardColor),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Badge(
            modifier = Modifier.size(24.dp),
            containerColor = colorBackground,
            contentColor = colorAccent,
            content = {
                Text(place.toString())
            })

        Spacer(Modifier.width(5.dp))

        Image(
            painterResource(ratedRiskReason.riskReason.getDrawable()),
            "Risk reasons",
            modifier = Modifier
                .size(36.dp)
                .background(purpleLight, RoundedCornerShape(10.dp))
                .padding(4.dp),
            colorFilter = ColorFilter.tint(purpleMain)
        )
        Spacer(Modifier.width(5.dp))
        Text(
            stringResource(ratedRiskReason.riskReason.toStringRes()),
            color = onCardTitleText,
            fontSize = 14.sp,
            modifier = Modifier.width(140.dp)
        )
        Spacer(Modifier.weight(1f))
        Chip(
            stringResource(
                when (place) {
                    1 -> R.string.stats_strong_influnce
                    in 2..3 -> R.string.stats_medium_influence
                    else -> R.string.stats_low_influence
                }
            ), fontSize = 12.sp, contentColor = colorAccent, containerColor = colorBackground,
            modifier = Modifier
        )
    }
}