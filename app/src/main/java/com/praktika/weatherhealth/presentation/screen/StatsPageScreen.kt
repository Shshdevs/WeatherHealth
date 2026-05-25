package com.praktika.weatherhealth.presentation.screen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.praktika.weatherhealth.presentation.ui.content.StatsPageContent
import com.praktika.weatherhealth.presentation.viewmodels.UserStatsViewModel

@Composable
fun StatsScreen(viewModel: UserStatsViewModel) {
    val uiModel by viewModel.userStatsPageUiModel.collectAsState()
    StatsPageContent(uiModel, viewModel::onEvent)
}