package com.praktika.weatherhealth.presentation.screen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.praktika.weatherhealth.presentation.ui.content.DiaryPageContent
import com.praktika.weatherhealth.presentation.viewmodels.DiaryViewModel

@Composable
fun DiaryScreen(viewModel: DiaryViewModel) {
    val uiModel by viewModel.diaryPageUiModel.collectAsState()
    DiaryPageContent(uiModel, viewModel::onEvent)
}