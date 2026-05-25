package com.praktika.weatherhealth.presentation.ui.widgets

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.presentation.model.WellbeingChartPoint
import com.praktika.weatherhealth.presentation.ui.theme.gray


@Composable
fun ChartXAxisLabels(
    points: List<WellbeingChartPoint>,
) {
    val labels = points
        .sortedBy { it.day }
        .map { it.day.toString() }

    if (labels.isEmpty()) return

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        horizontalArrangement = if (labels.size == 1) {
            Arrangement.Center
        } else {
            Arrangement.SpaceBetween
        },
    ) {
        labels.forEach { label ->
            Text(
                text = label,
                color = gray,
                fontSize = 14.sp,
            )
        }
    }
}