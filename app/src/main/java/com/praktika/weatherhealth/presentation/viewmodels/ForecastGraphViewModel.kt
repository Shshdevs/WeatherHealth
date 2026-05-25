package com.praktika.weatherhealth.presentation.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.praktika.weatherhealth.domain.model.Prediction
import com.praktika.weatherhealth.domain.state.UiState
import com.praktika.weatherhealth.domain.usecases.weatherHealth.GetPredictionsUseCase
import com.praktika.weatherhealth.domain.usecases.weatherHealth.LoadPredictionsUseCase
import com.praktika.weatherhealth.presentation.events.ForecastPageEvents
import com.praktika.weatherhealth.presentation.events.PredictionPageEvents
import com.praktika.weatherhealth.presentation.model.ForecastPageUiModel
import com.praktika.weatherhealth.presentation.navigation.Destination
import com.praktika.weatherhealth.presentation.navigation.Navigator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ForecastGraphViewModel(
    private val navigator: Navigator,
    private val loadPredictionsUseCase: LoadPredictionsUseCase,
    private val getPredictionsUseCase: GetPredictionsUseCase,
) : ViewModel() {

    private val _forecastPageUiModel = MutableStateFlow(ForecastPageUiModel())

    val forecastPageUiModel: StateFlow<ForecastPageUiModel> =
        _forecastPageUiModel.asStateFlow()

    private val _navigatedPrediction = MutableStateFlow<Prediction?>(null)
    val navigatedPrediction = _navigatedPrediction.asStateFlow()

    init {
        loadPredictions()
    }

    fun onForecastPageEvent(event: ForecastPageEvents) {
        when (event) {
            is ForecastPageEvents.OnNavigatePrediction -> {
                _navigatedPrediction.value = event.prediction
                navigator.navigate(Destination.PredictionPage.create(event.prediction))
            }

            ForecastPageEvents.OnNextPrediction -> {
                _forecastPageUiModel.update { uiState ->
                    uiState.copy(
                        currentPredictionIndex = if (uiState.currentPredictionIndex != 7) uiState.currentPredictionIndex + 1 else uiState.currentPredictionIndex
                    )
                }
            }


            ForecastPageEvents.OnPreviousPrediction -> {
                _forecastPageUiModel.update { uiState ->
                    uiState.copy(
                        currentPredictionIndex = if (uiState.currentPredictionIndex != 0) uiState.currentPredictionIndex - 1 else 0
                    )
                }
            }

            ForecastPageEvents.OnShowModelInfo -> {
                _forecastPageUiModel.update { uiState ->
                    uiState.copy(
                        showModelInfo = !uiState.showModelInfo
                    )
                }
            }

            ForecastPageEvents.OnNavigateNotifications -> {}
            ForecastPageEvents.OnReload -> {
                loadPredictions()
            }
            ForecastPageEvents.RequestPermissions -> TODO()
        }
    }

    fun loadPredictions(){
        viewModelScope.launch {
            _forecastPageUiModel.update { uiModel ->
                uiModel.copy(UiState.Loading)
            }
            loadPredictionsUseCase().fold(
                onSuccess = {
                    getPredictionsUseCase().collect { result ->
                        if (result.isSuccess) {
                            result.getOrNull()?.let {
                                _forecastPageUiModel.update { uiState ->
                                    uiState.copy(
                                        predictionsUiState = UiState.Success(it),
                                        currentPredictionIndex = 1
                                    )
                                }
                            }
                        }
                    }
                },
                onFailure = { e ->
                    _forecastPageUiModel.update { uiModel ->
                        uiModel.copy(UiState.Error(e.message.toString(), e))
                    }
                    Log.d("API", e.message.toString())
                }
            )
        }
    }
    fun onPredictionPageEvent(event: PredictionPageEvents) {
        when (event) {
            PredictionPageEvents.OnGoBack -> {
                _navigatedPrediction.value = null
                navigator.back()
            }
        }
    }
}