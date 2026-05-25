package com.praktika.weatherhealth.presentation.screen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.praktika.weatherhealth.presentation.ui.content.PredictionPageContent
import com.praktika.weatherhealth.presentation.viewmodels.ForecastGraphViewModel

@Composable
fun PredictionPageScreen(viewModel: ForecastGraphViewModel) {
    val prediction by viewModel.navigatedPrediction.collectAsState()

    prediction?.let { prediction ->
        PredictionPageContent(prediction, viewModel::onPredictionPageEvent)
    }
}