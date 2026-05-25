package com.praktika.weatherhealth.presentation.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.praktika.weatherhealth.domain.extensions.nextWeekStart
import com.praktika.weatherhealth.domain.extensions.previousWeekStart
import com.praktika.weatherhealth.domain.extensions.startOfWeek
import com.praktika.weatherhealth.domain.state.UiState
import com.praktika.weatherhealth.domain.usecases.datetime.GetDiaryWeekUseCase
import com.praktika.weatherhealth.domain.usecases.datetime.GetTodayUseCase
import com.praktika.weatherhealth.domain.usecases.diary.ObserveDiaryDailyUseCase
import com.praktika.weatherhealth.presentation.events.DiaryPageEvents
import com.praktika.weatherhealth.presentation.mappers.mapDiaryDaily
import com.praktika.weatherhealth.presentation.mappers.toUi
import com.praktika.weatherhealth.presentation.model.DiaryPageUiModel
import com.praktika.weatherhealth.presentation.navigation.Destination
import com.praktika.weatherhealth.presentation.navigation.Navigator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DiaryViewModel(
    private val navigator: Navigator,
    private val observeDiaryDailyUseCase: ObserveDiaryDailyUseCase,
    private val getTodayUseCase: GetTodayUseCase,
    private val getDiaryWeekUseCase: GetDiaryWeekUseCase,
) : ViewModel() {

    private val _diaryPageUiModel = MutableStateFlow(
        DiaryPageUiModel(
            selectedDate = getTodayUseCase(),
            visibleWeekStartDate = getTodayUseCase().startOfWeek()
        )
    )

    val diaryPageUiModel: StateFlow<DiaryPageUiModel> = _diaryPageUiModel.asStateFlow()

    init {
        load()
    }


    fun onEvent(event: DiaryPageEvents) {
        when (event) {
            is DiaryPageEvents.OnDateClick -> {
                _diaryPageUiModel.update { state ->
                    state.copy(
                        selectedDate = event.date,
                        visibleWeekStartDate = event.date.startOfWeek()
                    ).rebuild()
                }
            }

            DiaryPageEvents.OnNavigateCreateEntry -> {
                navigator.navigate(Destination.NewDiaryEntry.route)
            }

            is DiaryPageEvents.OnNavigateDiaryEntry -> {
                navigator.navigate(
                    Destination.DiaryEntry.create(
                        event.entry.id ?: "${event.entry.localDate}:${event.entry.localTime}"
                    )
                )
            }

            DiaryPageEvents.OnNextWeekClick -> {
                _diaryPageUiModel.update { state ->
                    state.copy(
                        visibleWeekStartDate = state.visibleWeekStartDate.nextWeekStart()
                    ).rebuild()
                }
            }

            DiaryPageEvents.OnPreviousWeekClick -> {
                _diaryPageUiModel.update { state ->
                    state.copy(
                        visibleWeekStartDate = state.visibleWeekStartDate.previousWeekStart()
                    ).rebuild()
                }
            }

            DiaryPageEvents.OnRetry -> {
                load()
            }

        }
    }

    fun load() {
        _diaryPageUiModel.update { it.rebuild() }
        viewModelScope.launch {
            observeDiaryDailyUseCase().collect { result ->
                result.fold(
                    onSuccess = { entries ->
                        _diaryPageUiModel.update { uiModel ->
                            val diariesDaily = entries.mapDiaryDaily()

                            uiModel.copy(
                                diariesDaily = UiState.Success(diariesDaily),
                            )
                        }
                    },
                    onFailure = { e ->
                        _diaryPageUiModel.update { uiModel ->
                            Log.d("Diary Daily", e.message.toString())

                            uiModel.copy(diariesDaily = UiState.Error(e.message.toString()))
                        }
                    }
                )
            }
        }
    }

    private fun DiaryPageUiModel.rebuild(): DiaryPageUiModel {

        val weekDays = getDiaryWeekUseCase(
            visibleWeekStartDate = visibleWeekStartDate,
            selectedDate = selectedDate,

            ).map { it.toUi() }

        return copy(weekDays = weekDays)
    }
}