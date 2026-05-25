package com.praktika.weatherhealth.presentation.events

import com.praktika.weatherhealth.domain.model.Prediction

sealed class ForecastPageEvents {
    data class OnNavigatePrediction(val prediction: Prediction) : ForecastPageEvents()
    object OnPreviousPrediction : ForecastPageEvents()
    object OnNextPrediction : ForecastPageEvents()
    object OnNavigateNotifications : ForecastPageEvents()
    object OnShowModelInfo : ForecastPageEvents()

    object OnReload : ForecastPageEvents()
    object RequestPermissions : ForecastPageEvents()

}