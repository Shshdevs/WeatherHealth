package com.praktika.weatherhealth.presentation.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.praktika.weatherhealth.domain.usecases.user.UpdateUserProfileUseCase
import com.praktika.weatherhealth.presentation.events.OnboardingFormEvents
import com.praktika.weatherhealth.presentation.model.OnboardingFormUiModel
import com.praktika.weatherhealth.presentation.navigation.Destination
import com.praktika.weatherhealth.presentation.navigation.Navigator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class OnboardingFormViewModel(
    private val navigator: Navigator,
    private val updateUserUserUseCase: UpdateUserProfileUseCase,
) : ViewModel() {

    private val _onboardingFormUiModel = MutableStateFlow(OnboardingFormUiModel())
    val onboardingFormUiModel = _onboardingFormUiModel.asStateFlow()

    fun onEvent(event: OnboardingFormEvents) {
        when (event) {
            is OnboardingFormEvents.OnBirthDateChange -> {
                _onboardingFormUiModel.update { uiModel ->
                    uiModel.copy(dateBirth = uiModel.formatBirthDate(event.birthDate))
                }
            }

            OnboardingFormEvents.OnChangeCategoryDropDownExpanded -> {
                _onboardingFormUiModel.update { uiModel -> uiModel.copy(categoryDropDownExpanded = !uiModel.categoryDropDownExpanded) }
            }

            is OnboardingFormEvents.OnMeteosensitivityChange -> {
                _onboardingFormUiModel.update { uiModel -> uiModel.copy(meteosensitivityScore = event.score) }
            }

            is OnboardingFormEvents.OnNameChanged -> {
                _onboardingFormUiModel.update { uiModel ->
                    uiModel.copy(
                        name = event.name,
                        isNameError = event.name.isBlank() || event.name.length > 35
                    )
                }

            }

            is OnboardingFormEvents.OnSelectUserHealthCategory -> {
                _onboardingFormUiModel.update { uiModel ->
                    uiModel.copy(
                        healthCategory = event.category,
                        categoryDropDownExpanded = false
                    )
                }
            }

            OnboardingFormEvents.OnSubmit -> {
                viewModelScope.launch {
                    if (_onboardingFormUiModel.value.checkBirthDateRegex() && !_onboardingFormUiModel.value.isNameError) {
                        _onboardingFormUiModel.update { uiModel -> uiModel.copy(showLoading = true) }

                        updateUserUserUseCase(
                            name = _onboardingFormUiModel.value.name,
                            birthDate = _onboardingFormUiModel.value.dateBirth.text,
                            category = _onboardingFormUiModel.value.healthCategory,
                            meteosensitivityScore = _onboardingFormUiModel.value.meteosensitivityScore
                        ).fold(
                            onSuccess = { navigator.navigate(Destination.ForecastGraph.route) },
                            onFailure = {
                                _onboardingFormUiModel.update { uiModel ->
                                    uiModel.copy(showLoading = false)
                                }
                                Log.d("Onboarding debug", it.toString())
                            }
                        )
                    }
                }
            }
        }

    }
}