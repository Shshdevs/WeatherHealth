package com.praktika.weatherhealth.presentation.screen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.praktika.weatherhealth.presentation.ui.content.SignUpPageContent
import com.praktika.weatherhealth.presentation.viewmodels.AuthViewModel

@Composable
fun SignUpScreen(viewModel: AuthViewModel) {
    val signUpUiModel by viewModel.signUpPageUiModel.collectAsState()
    SignUpPageContent(signUpUiModel, viewModel::onEventSignUp)
}