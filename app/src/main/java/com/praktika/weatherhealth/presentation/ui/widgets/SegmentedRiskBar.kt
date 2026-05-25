package com.praktika.weatherhealth.presentation.ui.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.domain.enums.RiskLevel
import com.praktika.weatherhealth.domain.extensions.toStringRes
import com.praktika.weatherhealth.presentation.ui.theme.green
import com.praktika.weatherhealth.presentation.ui.theme.greenLight
import com.praktika.weatherhealth.presentation.ui.theme.orange
import com.praktika.weatherhealth.presentation.ui.theme.orangeLight
import com.praktika.weatherhealth.presentation.ui.theme.red
import com.praktika.weatherhealth.presentation.ui.theme.redLight
import com.praktika.weatherhealth.presentation.ui.theme.whiteTinted
import kotlin.math.roundToInt


@Composable
fun SegmentedRiskBar(
    riskScore: Float,
    riskLevel: RiskLevel,
    modifier: Modifier = Modifier,
    segments: Int = 20,
    gap: Dp = 4.dp,
    height: Dp = 16.dp,
) {
    val safeProgress = riskScore.coerceIn(0f, 1f)
    val filledSegments = (safeProgress * segments).roundToInt()
    val filledColor = when (riskLevel) {
        RiskLevel.LOW -> green
        RiskLevel.MEDIUM -> orange
        RiskLevel.HIGH -> red
    }
    val pillColor = when (riskLevel) {
        RiskLevel.LOW -> greenLight
        RiskLevel.MEDIUM -> orangeLight
        RiskLevel.HIGH -> redLight
    }

    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                stringResource(riskLevel.toStringRes()),
                modifier = Modifier
                    .background(pillColor, CircleShape)
                    .padding(vertical = 10.dp, horizontal = 20.dp),
                color = filledColor,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.width(10.dp))
            Text(
                (riskScore * 100).roundToInt().toString() + "%",
                color = filledColor,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(Modifier.height(10.dp))
        Row(
            modifier = modifier.height(height),
            horizontalArrangement = Arrangement.spacedBy(gap)
        ) {
            repeat(segments) { index ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(3.dp))
                        .background(
                            if (index < filledSegments) filledColor else whiteTinted
                        )
                )
            }
        }
    }
}
