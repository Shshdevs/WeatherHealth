package com.praktika.weatherhealth.presentation.screen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.praktika.weatherhealth.presentation.ui.content.OnboardingFormContent
import com.praktika.weatherhealth.presentation.viewmodels.OnboardingFormViewModel

@Composable
fun OnboardingFormScreen(viewModel: OnboardingFormViewModel) {
    val uiModel by viewModel.onboardingFormUiModel.collectAsState()
    OnboardingFormContent(uiModel, viewModel::onEvent)
}