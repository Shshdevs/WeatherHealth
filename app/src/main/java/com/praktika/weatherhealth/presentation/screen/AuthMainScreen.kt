package com.praktika.weatherhealth.presentation.screen

import androidx.compose.runtime.Composable
import com.praktika.weatherhealth.presentation.ui.content.AuthMainPageContent
import com.praktika.weatherhealth.presentation.viewmodels.AuthViewModel

@Composable
fun AuthMainPage(viewModel: AuthViewModel) {
    AuthMainPageContent(viewModel::onAuthMainEvent)
}