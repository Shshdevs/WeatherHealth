package com.praktika.weatherhealth.presentation.ui.cards

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.dp
import com.praktika.weatherhealth.domain.model.Prediction
import com.praktika.weatherhealth.presentation.ui.components.PredictionHeader
import com.praktika.weatherhealth.presentation.ui.widgets.PossibleSymptoms
import com.praktika.weatherhealth.presentation.ui.widgets.RecommendationsItem
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import com.praktika.weatherhealth.presentation.ui.widgets.PossibleRisksReasonsItem
import com.praktika.weatherhealth.presentation.ui.widgets.WeatherRow

@Composable
fun PredictionCardItem(prediction: Prediction, modifier: Modifier = Modifier, onClick: () -> Unit) {

    ElevatedCard(
        modifier = modifier
            .fillMaxWidth()
            .scale(0.95f),
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = whiteCardColor)
    ) {
        Column(Modifier.padding(10.dp)) {
            PredictionHeader(prediction = prediction)
            Spacer(Modifier.height(15.dp))
            WeatherRow(prediction.weather, Modifier.padding(horizontal = 10.dp))
            if (prediction.predictedSymptoms.isNotEmpty()) {
                Spacer(Modifier.height(15.dp))
                PossibleSymptoms(
                    prediction.predictedSymptoms,
                    modifier = Modifier.padding(horizontal = 5.dp)
                )
            }
            if (prediction.riskReasons.isNotEmpty()) {
                Spacer(Modifier.height(10.dp))

                PossibleRisksReasonsItem(
                    prediction.riskReasons,
                    modifier = Modifier.padding(horizontal = 5.dp)
                )
            }
            Spacer(Modifier.height(10.dp))
            RecommendationsItem()
        }
    }
}

