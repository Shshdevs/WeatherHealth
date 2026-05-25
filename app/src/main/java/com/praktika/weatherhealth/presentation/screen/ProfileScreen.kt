package com.praktika.weatherhealth.presentation.screen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.praktika.weatherhealth.presentation.ui.content.ProfilePageContent
import com.praktika.weatherhealth.presentation.viewmodels.UserProfilePageViewModel

@Composable
fun ProfileScreen(viewModel: UserProfilePageViewModel) {
    val uiModel by viewModel.userProfilePageUiModel.collectAsState()
    ProfilePageContent(uiModel, viewModel::onEvent)
}