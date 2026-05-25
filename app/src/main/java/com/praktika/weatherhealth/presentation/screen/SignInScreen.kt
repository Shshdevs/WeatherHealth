package com.praktika.weatherhealth.presentation.screen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.praktika.weatherhealth.presentation.ui.content.SignInPageContent
import com.praktika.weatherhealth.presentation.viewmodels.AuthViewModel

@Composable
fun SignInScreen(viewModel: AuthViewModel) {
    val signInPageUiModel by viewModel.signInPageUiModel.collectAsState()
    SignInPageContent(signInPageUiModel, viewModel::onEventSignIn)
}