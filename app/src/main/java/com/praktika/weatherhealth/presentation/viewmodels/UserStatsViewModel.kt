package com.praktika.weatherhealth.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.praktika.weatherhealth.domain.model.DatedWellbeingScores
import com.praktika.weatherhealth.domain.model.UserStats
import com.praktika.weatherhealth.domain.state.UiState
import com.praktika.weatherhealth.domain.usecases.datetime.GetTodayUseCase
import com.praktika.weatherhealth.domain.usecases.mlModel.GetUserMlModelUseCase
import com.praktika.weatherhealth.domain.usecases.user.ObserveUserStatsUseCase
import com.praktika.weatherhealth.presentation.events.UserStatsPageEvents
import com.praktika.weatherhealth.presentation.model.UserStatsPageUiModel
import com.praktika.weatherhealth.presentation.model.WellbeingChartPoint
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.minus

class UserStatsViewModel(
    private val observeUserStatsUseCase: ObserveUserStatsUseCase,
    private val getUserModelUseCase: GetUserMlModelUseCase,
    private val getTodayUseCase: GetTodayUseCase,
) : ViewModel() {
    private val _userStatsPageUiModel = MutableStateFlow(UserStatsPageUiModel())
    val userStatsPageUiModel = _userStatsPageUiModel.asStateFlow()

    init {
        load()
        loadUserMlModel()
    }

    fun onEvent(event: UserStatsPageEvents) {
        when (event) {
            is UserStatsPageEvents.OnChartPeriodSelected -> {
                _userStatsPageUiModel.update { uiModel ->
                    val chartPoints =
                        collectChartPoints(
                            (uiModel.userStats as UiState.Success<UserStats>).data.datedWellbeingScores,
                            event.chartPeriod
                        )
                    uiModel.copy(
                        chartPeriod = event.chartPeriod,
                        chartPoints = chartPoints
                    )
                }
            }

            UserStatsPageEvents.OnRetry -> {
                load()
            }

            UserStatsPageEvents.OnRetryLoadModel -> {
                loadUserMlModel()
            }
        }
    }

    private fun load() {
        viewModelScope.launch {
            _userStatsPageUiModel.update { uiModel ->
                uiModel.copy(UiState.Loading)
            }
            observeUserStatsUseCase().collect { result ->
                result.fold(
                    onSuccess = { userStats ->
                        _userStatsPageUiModel.update { uiModel ->
                            uiModel.copy(
                                UiState.Success(userStats),
                                chartPoints = collectChartPoints(
                                    userStats.datedWellbeingScores,
                                    uiModel.chartPeriod,
                                ),
                                averageWellbeing = calculateAverageWellBeing(userStats.datedWellbeingScores)
                            )
                        }
                    },
                    onFailure = { error ->
                        _userStatsPageUiModel.update { uiModel ->
                            uiModel.copy(UiState.Error(error.message.toString()))
                        }
                    }
                )
            }
        }
    }

    private fun loadUserMlModel() {
        _userStatsPageUiModel.update { uiModel ->
            uiModel.copy(mlModel = UiState.Loading)
        }
        viewModelScope.launch {
            getUserModelUseCase().collect { result ->
                result.fold(
                    onSuccess = { mlModel ->
                        _userStatsPageUiModel.update { uiModel ->
                            uiModel.copy(mlModel = UiState.Success(mlModel))
                        }
                    },
                    onFailure = { error ->
                        _userStatsPageUiModel.update { uiModel ->
                            uiModel.copy(mlModel = UiState.Error(error.message.toString()))
                        }
                    }
                )
            }
        }
    }

    private fun collectChartPoints(
        datedWellbeingScores: List<DatedWellbeingScores>,
        chartPeriod: Int,
    ): List<WellbeingChartPoint> {
        val today = getTodayUseCase()
        val periodStart = today.minus(DatePeriod(days = chartPeriod - 1))

        return datedWellbeingScores
            .asSequence()
            .filter { it.date in periodStart..today }
            .sortedBy { it.date }
            .map {
                WellbeingChartPoint(
                    day = it.date.day,
                    score = it.score
                )
            }
            .toList()
    }

    private fun calculateAverageWellBeing(datedWellbeingScores: List<DatedWellbeingScores>): Double {
        return datedWellbeingScores.map { it.score }.average()
    }
}