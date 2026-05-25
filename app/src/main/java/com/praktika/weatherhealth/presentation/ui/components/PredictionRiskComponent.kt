package com.praktika.weatherhealth.presentation.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.praktika.weatherhealth.domain.model.Prediction
import com.praktika.weatherhealth.presentation.ui.widgets.SegmentedRiskBar
import com.praktika.weatherhealth.presentation.ui.widgets.TimeOfDayItem

@Composable
fun PredictionHeader(prediction: Prediction) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        TimeOfDayItem(prediction.period)
        Spacer(Modifier.weight(1f))

        SegmentedRiskBar(
            prediction.riskScore.toFloat(), prediction.riskLevel,
            modifier = Modifier.fillMaxWidth(0.8f),
            segments = 10,
            height = 10.dp
        )
    }
}