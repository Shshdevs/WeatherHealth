package com.praktika.weatherhealth.domain.usecases.weatherHealth

import com.praktika.weatherhealth.domain.repository.WeatherHealthRepository
import com.praktika.weatherhealth.presentation.model.DailyPredictions
import kotlinx.coroutines.flow.map

class GetPredictionsUseCase(
    private val weatherHealthRepository: WeatherHealthRepository
) {
    operator fun invoke() = weatherHealthRepository.predictions.map { res ->
        res.map { predictions ->
            val grouped = predictions.groupBy { it.forecastDate }
            grouped.map { (date, predictions) -> DailyPredictions(date, predictions) }
        }
    }
}