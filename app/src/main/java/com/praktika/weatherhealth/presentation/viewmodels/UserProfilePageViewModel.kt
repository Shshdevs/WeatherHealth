package com.praktika.weatherhealth.presentation.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.praktika.weatherhealth.domain.model.AllowedNotificationHours
import com.praktika.weatherhealth.domain.model.UserSettings
import com.praktika.weatherhealth.domain.state.UiState
import com.praktika.weatherhealth.domain.usecases.mlModel.GetUserMlModelUseCase
import com.praktika.weatherhealth.domain.usecases.settings.ObserveUserSettingsUseCase
import com.praktika.weatherhealth.domain.usecases.settings.UpdateUserSettingsUseCase
import com.praktika.weatherhealth.domain.usecases.user.LogOutUseCase
import com.praktika.weatherhealth.domain.usecases.user.ObserveUserUseCase
import com.praktika.weatherhealth.domain.usecases.user.SendPasswordResetLinkUseCase
import com.praktika.weatherhealth.domain.usecases.user.UpdateUserProfileUseCase
import com.praktika.weatherhealth.presentation.events.NotificationsSettingsCardEvents
import com.praktika.weatherhealth.presentation.events.ProfilePageEvents
import com.praktika.weatherhealth.presentation.events.ProfileSettingsCardEvents
import com.praktika.weatherhealth.presentation.model.NotificationsSettingsCardUiModel
import com.praktika.weatherhealth.presentation.model.ProfilePageUiModel
import com.praktika.weatherhealth.presentation.model.ProfileSettingsCardUiModel
import com.praktika.weatherhealth.presentation.navigation.Navigator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class UserProfilePageViewModel(
    private val navigator: Navigator,
    private val logOutUseCase: LogOutUseCase,
    private val sendPasswordResetLinkUseCase: SendPasswordResetLinkUseCase,
    private val observeUserUseCase: ObserveUserUseCase,
    private val getUserMlModelUseCase: GetUserMlModelUseCase,
    private val observeUserSettings: ObserveUserSettingsUseCase,
    private val updateUserProfileUseCase: UpdateUserProfileUseCase,
    private val updateUserSettingsUseCase: UpdateUserSettingsUseCase,
) : ViewModel() {

    private val _userProfilePageUiModel = MutableStateFlow(ProfilePageUiModel())
    val userProfilePageUiModel = _userProfilePageUiModel.asStateFlow()

    init {
        load()
    }

    fun onEvent(event: ProfilePageEvents) {
        when (event) {
            ProfilePageEvents.OnChangeOpenEditInfo -> {
                _userProfilePageUiModel.update { uiModel -> uiModel.copy(editProfileOpen = !uiModel.editProfileOpen) }
                navigator.changeMenuVisibility(!_userProfilePageUiModel.value.editProfileOpen)
            }

            ProfilePageEvents.OnChangeOpenSettings -> {
                _userProfilePageUiModel.update { uiModel -> uiModel.copy(settingsOpen = !uiModel.settingsOpen) }
                navigator.changeMenuVisibility(!_userProfilePageUiModel.value.settingsOpen)
            }

            ProfilePageEvents.OnRetry -> {
                load()
            }

            ProfilePageEvents.OnChangeOpenLogOut -> {
                _userProfilePageUiModel.update { uiModel -> uiModel.copy(logOutAlertOpened = !uiModel.logOutAlertOpened) }
            }

            ProfilePageEvents.OnChangeOpenNotificationsSettings -> {
                _userProfilePageUiModel.update { uiModel -> uiModel.copy(notificationsSettingsOpen = !uiModel.notificationsSettingsOpen) }
                navigator.changeMenuVisibility(!_userProfilePageUiModel.value.notificationsSettingsOpen)
            }

            ProfilePageEvents.OnChangeOpenResetPassword -> {
                _userProfilePageUiModel.update { uiModel -> uiModel.copy(resetPasswordAlert = !uiModel.resetPasswordAlert) }
            }

            is ProfileSettingsCardEvents.OnBirthDateChange -> {
                _userProfilePageUiModel.update { uiModel ->
                    uiModel.copy(
                        profileSettingsCardUiModel = uiModel.profileSettingsCardUiModel.copy(
                            birthDate = uiModel.profileSettingsCardUiModel.formatBirthDate(event.birthDate),
                        )
                    )

                }
            }

            ProfileSettingsCardEvents.OnChangeCategoryDropDownExpanded -> {
                _userProfilePageUiModel.update { uiModel ->
                    uiModel.copy(
                        profileSettingsCardUiModel = uiModel.profileSettingsCardUiModel.copy(
                            dropDownMenuExposed = !uiModel.profileSettingsCardUiModel.dropDownMenuExposed
                        )
                    )
                }
            }

            is ProfileSettingsCardEvents.OnMeteosensitivityChange -> {
                _userProfilePageUiModel.update { uiModel ->
                    uiModel.copy(
                        profileSettingsCardUiModel = uiModel.profileSettingsCardUiModel.copy(
                            meteosensitivityScore = event.score
                        )
                    )
                }
            }

            is ProfileSettingsCardEvents.OnNameChanged -> {
                _userProfilePageUiModel.update { uiModel ->
                    uiModel.copy(
                        profileSettingsCardUiModel = uiModel.profileSettingsCardUiModel.copy(
                            name = event.name,
                            isNameError = event.name.isBlank() || event.name.length > 35
                        )
                    )
                }
            }

            is ProfileSettingsCardEvents.OnSelectUserHealthCategory -> {
                _userProfilePageUiModel.update { uiModel ->
                    uiModel.copy(
                        profileSettingsCardUiModel = uiModel.profileSettingsCardUiModel.copy(
                            healthCategory = event.category
                        )
                    )
                }
            }

            ProfileSettingsCardEvents.OnSubmit -> {
                viewModelScope.launch {
                    if (!_userProfilePageUiModel.value.profileSettingsCardUiModel.isNameError && _userProfilePageUiModel.value.profileSettingsCardUiModel.checkBirthDateRegex()) {
                        _userProfilePageUiModel.update { uiModel -> uiModel.copy(showLoading = true) }

                        updateUserProfileUseCase(
                            name = _userProfilePageUiModel.value.profileSettingsCardUiModel.name,
                            birthDate = _userProfilePageUiModel.value.profileSettingsCardUiModel.birthDate.text,
                            category = _userProfilePageUiModel.value.profileSettingsCardUiModel.healthCategory,
                            meteosensitivityScore = _userProfilePageUiModel.value.profileSettingsCardUiModel.meteosensitivityScore
                        ).fold(
                            onSuccess = {
                                _userProfilePageUiModel.update { uiModel ->
                                    uiModel.copy(
                                        showLoading = false,
                                        editProfileOpen = false
                                    )
                                }
                            },
                            onFailure = {
                                _userProfilePageUiModel.update { uiModel ->
                                    uiModel.copy(
                                        showLoading = false
                                    )
                                }
                            }
                        )
                    }
                }
            }

            is NotificationsSettingsCardEvents.OnChangeAllowedNotificationsTimeFrom -> {
                _userProfilePageUiModel.update { uiModel ->
                    uiModel.copy(
                        notificationsSettingsCardUiModel = uiModel.notificationsSettingsCardUiModel.copy(
                            allowedNotificationHoursFrom = uiModel.notificationsSettingsCardUiModel.formatTime(
                                event.from
                            )
                        )
                    )
                }
            }

            is NotificationsSettingsCardEvents.OnChangeAllowedNotificationsTimeTo -> {
                _userProfilePageUiModel.update { uiModel ->
                    uiModel.copy(
                        notificationsSettingsCardUiModel = uiModel.notificationsSettingsCardUiModel.copy(
                            allowedNotificationHoursTo = uiModel.notificationsSettingsCardUiModel.formatTime(
                                event.to
                            )
                        )
                    )
                }
            }

            is NotificationsSettingsCardEvents.OnChangeOnlyHighRiskNotifications -> {
                _userProfilePageUiModel.update { uiModel ->
                    uiModel.copy(
                        notificationsSettingsCardUiModel = uiModel.notificationsSettingsCardUiModel.copy(
                            onlyHighRiskNotifications = event.enabled
                        )
                    )
                }
            }

            is NotificationsSettingsCardEvents.OnChangeSymptomsToNotifyAbout -> {
                _userProfilePageUiModel.update { uiModel ->
                    uiModel.copy(
                        notificationsSettingsCardUiModel = uiModel.notificationsSettingsCardUiModel.copy(
                            symptomsNotifyAbout = event.symptoms
                        )
                    )
                }
            }

            is NotificationsSettingsCardEvents.OnPushEnabled -> {
                _userProfilePageUiModel.update { uiModel ->
                    uiModel.copy(
                        notificationsSettingsCardUiModel = uiModel.notificationsSettingsCardUiModel.copy(
                            pushEnabled = event.enabled
                        )
                    )
                }
            }

            is NotificationsSettingsCardEvents.OnChangeSearchSymptomsQuery -> {
                _userProfilePageUiModel.update { uiModel ->
                    uiModel.copy(
                        notificationsSettingsCardUiModel = uiModel.notificationsSettingsCardUiModel.copy(
                            searchSymptomsQuery = event.query
                        )
                    )
                }
            }

            NotificationsSettingsCardEvents.OnChangeSymptomsExpanded -> {
                _userProfilePageUiModel.update { uiModel ->
                    uiModel.copy(
                        notificationsSettingsCardUiModel = uiModel.notificationsSettingsCardUiModel.copy(
                            symptomsExpanded = !uiModel.notificationsSettingsCardUiModel.symptomsExpanded
                        )
                    )
                }
            }

            NotificationsSettingsCardEvents.OnSubmit -> {
                viewModelScope.launch {
                    if (_userProfilePageUiModel.value.notificationsSettingsCardUiModel.checkTimeRegex()) {
                        _userProfilePageUiModel.update { uiModel -> uiModel.copy(showLoading = true) }
                        updateUserSettingsUseCase(_userProfilePageUiModel.value.notificationsSettingsCardUiModel.let {
                            UserSettings(
                                onlyHighRiskNotifications = it.onlyHighRiskNotifications,
                                allowedNotificationHours = AllowedNotificationHours(
                                    it.allowedNotificationHoursFrom.text,
                                    it.allowedNotificationHoursTo.text
                                ),
                                symptomsNotifyAbout = it.symptomsNotifyAbout,
                                pushEnabled = it.pushEnabled
                            )
                        }).onSuccess {
                            _userProfilePageUiModel.update { uiModel ->
                                uiModel.copy(
                                    showLoading = false,
                                    notificationsSettingsOpen = false
                                )
                            }
                        }.onFailure { error ->
                            _userProfilePageUiModel.update { uiModel -> uiModel.copy(showLoading = false) }
                            Log.d("Settings Debug", error.toString())
                        }
                    }
                }
            }

            ProfilePageEvents.OnLogOut -> {
                viewModelScope.launch {
                    logOutUseCase().onSuccess {
                        navigator.navigateLogOut()
                    }
                }
            }

            ProfilePageEvents.OnResetPassword -> {
                viewModelScope.launch {
                    try {
                        val email = (_userProfilePageUiModel.value.user as UiState.Success).data.email
                        sendPasswordResetLinkUseCase(email).onFailure { error ->
                            Log.d("Reset password", error.toString())
                        }
                    } catch (e: Exception){}

                }
            }
        }
    }

    fun load() {
        viewModelScope.launch {
            combine(
                observeUserUseCase(),
                getUserMlModelUseCase(),
                observeUserSettings()
            ) { user, ml, settings ->
                Triple(user, ml, settings)
            }.collect { (userResult, mlResult, settings) ->
                userResult.fold(
                    onSuccess = { user ->
                        mlResult.fold(
                            onSuccess = { ml ->
                                settings.onSuccess { settings ->
                                    _userProfilePageUiModel.update { uiModel ->
                                        uiModel.copy(
                                            user = UiState.Success(user),
                                            userMlModel = UiState.Success(ml),
                                            userSettings = UiState.Success(settings),
                                            notificationsSettingsCardUiModel = NotificationsSettingsCardUiModel.fromUserSettings(
                                                settings
                                            ),
                                            profileSettingsCardUiModel = ProfileSettingsCardUiModel.fromUser(
                                                user
                                            )
                                        )
                                    }
                                }
                            },
                            onFailure = { error ->
                                _userProfilePageUiModel.update { uiModel ->
                                    uiModel.copy(userMlModel = UiState.Error(error.message.toString()))
                                }
                            }
                        )
                    },
                    onFailure = { error ->
                        _userProfilePageUiModel.update { uiModel ->
                            uiModel.copy(user = UiState.Error(error.message.toString()))
                        }
                    }
                )
            }
        }
    }
}