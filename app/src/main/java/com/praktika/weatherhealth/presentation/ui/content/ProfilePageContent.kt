package com.praktika.weatherhealth.presentation.ui.content

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.model.User
import com.praktika.weatherhealth.domain.model.UserMlModel
import com.praktika.weatherhealth.domain.state.UiState
import com.praktika.weatherhealth.presentation.events.ProfilePageEvents
import com.praktika.weatherhealth.presentation.model.ProfilePageUiModel
import com.praktika.weatherhealth.presentation.ui.alerts.LoadingDialogAlert
import com.praktika.weatherhealth.presentation.ui.alerts.LogOutAlert
import com.praktika.weatherhealth.presentation.ui.alerts.ResetPasswordAlert
import com.praktika.weatherhealth.presentation.ui.cards.NotificationsSettingsCard
import com.praktika.weatherhealth.presentation.ui.cards.ProfileSettingsCard
import com.praktika.weatherhealth.presentation.ui.cards.SettingsCard
import com.praktika.weatherhealth.presentation.ui.components.ErrorCardComponent
import com.praktika.weatherhealth.presentation.ui.components.LoadingComponent
import com.praktika.weatherhealth.presentation.ui.components.ProfileHealthParamsComponent
import com.praktika.weatherhealth.presentation.ui.components.ProfileLocationComponent
import com.praktika.weatherhealth.presentation.ui.components.ProfilePersonalInformationComponent
import com.praktika.weatherhealth.presentation.ui.components.ProfileUserInfoComponent
import com.praktika.weatherhealth.presentation.ui.components.ProfileUserModelComponent
import com.praktika.weatherhealth.presentation.ui.custom.SlideVerticallyCardAnim
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfilePageContent(uiModel: ProfilePageUiModel, onEvent: (ProfilePageEvents) -> Unit) {
    Box {
        Column(
            Modifier
                .fillMaxSize()
                .background(whiteBackground)
        ) {
            TopAppBar(
                title = {
                    Text(
                        stringResource(R.string.profile),
                        fontSize = 24.sp,
                        color = titleTextColor,
                        fontWeight = FontWeight.SemiBold,
                    )
                },
                actions = {
                    IconButton(
                        onClick = { onEvent(ProfilePageEvents.OnChangeOpenSettings) }
                    ) { Icon(painterResource(R.drawable.settings), "Settings") }
                },
                colors = TopAppBarDefaults.topAppBarColors(whiteBackground)
            )

            when (uiModel.user) {
                is UiState.Error -> {
                    ErrorCardComponent(
                        { onEvent(ProfilePageEvents.OnRetry) },
                        Modifier.align(Alignment.CenterHorizontally)
                    )
                }

                UiState.Loading -> {
                    LoadingComponent(Modifier.fillMaxSize())
                }

                is UiState.Success<User> -> {
                    LazyColumn(Modifier.fillMaxSize()) {
                        item {
                            ProfileUserInfoComponent(
                                uiModel.user.data,
                                { onEvent(ProfilePageEvents.OnChangeOpenEditInfo) },
                                Modifier.scale(0.95f)
                            )
                        }
                        item {
                            ProfilePersonalInformationComponent(
                                uiModel.user.data,
                                Modifier.scale(0.95f)
                            )
                        }
                        item {
                            ProfileHealthParamsComponent(uiModel.user.data, Modifier.scale(0.95f))
                        }
                        item {
                            when (uiModel.userMlModel) {
                                is UiState.Error -> {}
                                UiState.Loading -> {}
                                is UiState.Success<UserMlModel> -> {
                                    ProfileUserModelComponent(
                                        uiModel.userMlModel.data,
                                        Modifier.scale(0.95f)
                                    )
                                }
                            }
                        }
                        item {
                            ProfileLocationComponent(uiModel.user.data, Modifier.scale(0.95f))
                        }
                    }
                }
            }
        }
        SlideVerticallyCardAnim(uiModel.settingsOpen) {
            SettingsCard(
                onDismiss = { onEvent(ProfilePageEvents.OnChangeOpenSettings) },
                onNotificationsSettings = {
                    onEvent(ProfilePageEvents.OnChangeOpenSettings); onEvent(
                    ProfilePageEvents.OnChangeOpenNotificationsSettings
                )
                },
                onChangePassword = { onEvent(ProfilePageEvents.OnChangeOpenResetPassword) },
                onLogOut = { onEvent(ProfilePageEvents.OnChangeOpenLogOut) }
            )
        }

        SlideVerticallyCardAnim(uiModel.editProfileOpen) {
            ProfileSettingsCard(
                onDismiss = { onEvent(ProfilePageEvents.OnChangeOpenEditInfo) },
                uiModel = uiModel.profileSettingsCardUiModel,
                onEvent = onEvent
            )
        }
        SlideVerticallyCardAnim(uiModel.notificationsSettingsOpen) {
            NotificationsSettingsCard(
                onDismiss = { onEvent(ProfilePageEvents.OnChangeOpenNotificationsSettings) },
                uiModel = uiModel.notificationsSettingsCardUiModel,
                onEvent = onEvent
            )
        }
        LoadingDialogAlert(uiModel.showLoading)
        LogOutAlert(
            uiModel.logOutAlertOpened,
            onLogOut = { onEvent(ProfilePageEvents.OnLogOut) },
            onCancel = { onEvent(ProfilePageEvents.OnChangeOpenLogOut) }
        )
        ResetPasswordAlert(
            visible = uiModel.resetPasswordAlert,
            onSendLink = { onEvent(ProfilePageEvents.OnResetPassword) },
            onClose = { onEvent(ProfilePageEvents.OnChangeOpenResetPassword) }
        )
    }
}