package com.praktika.weatherhealth.presentation.model

import com.praktika.weatherhealth.domain.state.UiState

data class ForecastPageUiModel(
    val predictionsUiState: UiState<List<DailyPredictions>> = UiState.Loading,
    val currentPredictionIndex: Int = 1,
    val navigateNotifications: Boolean = false,
    val showModelInfo: Boolean = true
)