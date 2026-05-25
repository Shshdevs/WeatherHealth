package com.praktika.weatherhealth.presentation.model

import com.praktika.weatherhealth.domain.model.UserMlModel
import com.praktika.weatherhealth.domain.model.UserStats
import com.praktika.weatherhealth.domain.state.UiState

data class UserStatsPageUiModel(
    val userStats: UiState<UserStats> = UiState.Loading,
    val mlModel: UiState<UserMlModel> = UiState.Loading,
    val chartPoints: List<WellbeingChartPoint> = emptyList(),
    val chartPeriod: Int = 30,
    val averageWellbeing: Double = 0.0
)