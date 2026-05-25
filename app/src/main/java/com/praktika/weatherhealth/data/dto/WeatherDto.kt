package com.praktika.weatherhealth.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class WeatherDto(
    val temperature: Float,
    val pressure: Float,
    val humidity: Float,
    val wind_speed: Float,
    val precipitation: Float,
    val kp_index: Float,
    val thunderstorm_probability: Float,
    val cloud_cover: Float,
    val sunshine_duration: Float,
    val pollen_index: Float
)