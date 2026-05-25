package com.praktika.weatherhealth.presentation.model

import com.praktika.weatherhealth.domain.model.User
import com.praktika.weatherhealth.domain.model.UserMlModel
import com.praktika.weatherhealth.domain.model.UserSettings
import com.praktika.weatherhealth.domain.state.UiState

data class ProfilePageUiModel(
    val user: UiState<User> = UiState.Loading,
    val userMlModel: UiState<UserMlModel> = UiState.Loading,
    val userSettings: UiState<UserSettings> = UiState.Loading,

    val showLoading: Boolean = false,

    val settingsOpen: Boolean = false,
    val notificationsSettingsOpen: Boolean = false,
    val editProfileOpen: Boolean = false,
    val logOutAlertOpened: Boolean = false,
    val resetPasswordAlert: Boolean = false,

    val notificationsSettingsCardUiModel: NotificationsSettingsCardUiModel = NotificationsSettingsCardUiModel(),
    val profileSettingsCardUiModel: ProfileSettingsCardUiModel = ProfileSettingsCardUiModel(),
)

