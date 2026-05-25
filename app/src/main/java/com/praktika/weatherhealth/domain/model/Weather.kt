package com.praktika.weatherhealth.domain.model

data class Weather(
    val temperature: Float,
    val pressure: Float,
    val humidity: Float,
    val windSpeed: Float,
    val precipitation: Float,
    val kpIndex: Float,
    val thunderstormProbability: Float,
    val cloudCover: Float,
    val sunshineDuration: Float,
    val pollenIndex: Float
)