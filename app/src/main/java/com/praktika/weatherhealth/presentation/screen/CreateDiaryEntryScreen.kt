package com.praktika.weatherhealth.presentation.screen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.praktika.weatherhealth.presentation.ui.content.CreateDiaryEntryPageContent
import com.praktika.weatherhealth.presentation.viewmodels.CreateDiaryEntryViewModel

@Composable
fun CreateDiaryEntryScreen(viewModel: CreateDiaryEntryViewModel) {
    val uiModel by viewModel.createDiaryEntryPageUiModel.collectAsState()

    CreateDiaryEntryPageContent(uiModel, viewModel::onEvent)
}