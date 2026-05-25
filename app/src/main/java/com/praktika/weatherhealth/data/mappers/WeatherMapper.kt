package com.praktika.weatherhealth.data.mappers

import com.praktika.weatherhealth.data.dto.WeatherDto
import com.praktika.weatherhealth.domain.model.Weather

fun WeatherDto.toDomain(): Weather {
    return Weather(
        temperature = temperature,
        pressure = pressure,
        humidity = humidity,
        windSpeed = wind_speed,
        precipitation = precipitation,
        kpIndex = kp_index,
        thunderstormProbability = thunderstorm_probability,
        cloudCover = cloud_cover,
        sunshineDuration = sunshine_duration,
        pollenIndex = pollen_index
    )
}

fun Weather.toDto(): WeatherDto {
    return WeatherDto(
        temperature = temperature,
        pressure = pressure,
        humidity = humidity,
        wind_speed = windSpeed,
        precipitation = precipitation,
        kp_index = kpIndex,
        thunderstorm_probability = thunderstormProbability,
        cloud_cover = cloudCover,
        sunshine_duration = sunshineDuration,
        pollen_index = pollenIndex
    )
}