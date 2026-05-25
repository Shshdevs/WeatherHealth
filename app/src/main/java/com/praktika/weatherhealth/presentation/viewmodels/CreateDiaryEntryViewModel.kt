package com.praktika.weatherhealth.presentation.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.praktika.weatherhealth.domain.usecases.datetime.GetCurrentDateTimeInfo
import com.praktika.weatherhealth.domain.usecases.weatherHealth.CreateDiaryEntryUseCase
import com.praktika.weatherhealth.presentation.events.CreateDiaryEntryPageEvents
import com.praktika.weatherhealth.presentation.model.CreateDiaryEntryPageUiModel
import com.praktika.weatherhealth.presentation.navigation.Navigator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CreateDiaryEntryViewModel(
    private val navigator: Navigator,
    private val getCurrentDateTimeInfo: GetCurrentDateTimeInfo,
    private val createDiaryEntryUseCase: CreateDiaryEntryUseCase,
) : ViewModel() {
    private val _createDiaryEntryPageUiModel =
        MutableStateFlow(CreateDiaryEntryPageUiModel(dateInfo = getCurrentDateTimeInfo()))
    val createDiaryEntryPageUiModel = _createDiaryEntryPageUiModel.asStateFlow()

    fun onEvent(event: CreateDiaryEntryPageEvents) {
        when (event) {
            is CreateDiaryEntryPageEvents.OnChangeWellbeingScore -> {
                _createDiaryEntryPageUiModel.update { uiModel ->
                    uiModel.copy(
                        diaryEntry = uiModel.diaryEntry.copy(
                            wellbeingScore = event.wellbeingScore
                        )
                    )
                }
            }

            is CreateDiaryEntryPageEvents.OnCoffeeCupsChange -> {
                _createDiaryEntryPageUiModel.update { uiModel ->
                    uiModel.copy(
                        diaryEntry = uiModel.diaryEntry.copy(
                            caffeineCups = event.cups
                        )
                    )
                }
            }

            CreateDiaryEntryPageEvents.OnGoBack -> {
                navigator.back()
            }

            CreateDiaryEntryPageEvents.OnOpenSymptoms -> {
                _createDiaryEntryPageUiModel.update { uiModel ->
                    uiModel.copy(
                        openSymptoms = !uiModel.openSymptoms
                    )
                }
            }

            is CreateDiaryEntryPageEvents.OnSymptomsChange -> {
                _createDiaryEntryPageUiModel.update { uiModel ->
                    uiModel.copy(
                        diaryEntry = uiModel.diaryEntry.copy(
                            symptoms = if (event.symptom in uiModel.diaryEntry.symptoms) {
                                uiModel.diaryEntry.symptoms - event.symptom
                            } else {
                                uiModel.diaryEntry.symptoms + event.symptom
                            }
                        )
                    )
                }
            }

            is CreateDiaryEntryPageEvents.OnWaterChange -> {
                _createDiaryEntryPageUiModel.update { uiModel ->
                    uiModel.copy(
                        diaryEntry = uiModel.diaryEntry.copy(
                            waterLiters = event.litres
                        )
                    )
                }
            }

            CreateDiaryEntryPageEvents.OnSave -> {
                viewModelScope.launch {
                    _createDiaryEntryPageUiModel.update { uiModel ->
                        uiModel.copy(showLoading = true)
                    }
                    createDiaryEntryUseCase(_createDiaryEntryPageUiModel.value.diaryEntry).fold(
                        onSuccess = {
                            navigator.back()
                        },
                        onFailure = { e ->
                            _createDiaryEntryPageUiModel.update { uiModel ->
                                uiModel.copy(showLoading = false)
                            }
                            Log.d("Create Diary Entry", e.toString())
                        }
                    )
                }
            }

            is CreateDiaryEntryPageEvents.OnChangeMedicationsTaken -> {
                _createDiaryEntryPageUiModel.update { uiModel ->
                    uiModel.copy(
                        diaryEntry = uiModel.diaryEntry.copy(
                            medicationsTaken = event.medicationsTaken
                        )
                    )
                }
            }

            is CreateDiaryEntryPageEvents.OnPulseChange -> {
                _createDiaryEntryPageUiModel.update { uiModel ->
                    uiModel.copy(
                        diaryEntry = uiModel.diaryEntry.copy(
                            pulse = event.pulse
                        )
                    )
                }
            }

            is CreateDiaryEntryPageEvents.OnActivityLevelChange -> {
                _createDiaryEntryPageUiModel.update { uiModel ->
                    uiModel.copy(
                        diaryEntry = uiModel.diaryEntry.copy(
                            activityLevel = event.activityLevel
                        )
                    )
                }
            }

            CreateDiaryEntryPageEvents.OnOpenAdditional -> {
                _createDiaryEntryPageUiModel.update { uiModel ->
                    uiModel.copy(openAdditionalFeatures = !uiModel.openAdditionalFeatures)
                }
            }

            is CreateDiaryEntryPageEvents.OnSleepHoursChange -> {
                _createDiaryEntryPageUiModel.update { uiModel ->
                    uiModel.copy(
                        diaryEntry = uiModel.diaryEntry.copy(
                            sleepHours = event.hours
                        )
                    )
                }
            }

            is CreateDiaryEntryPageEvents.OnStressScoreChange -> {
                _createDiaryEntryPageUiModel.update { uiModel ->
                    uiModel.copy(
                        diaryEntry = uiModel.diaryEntry.copy(
                            stressScore = event.stressScore
                        )
                    )
                }
            }
        }
    }
}