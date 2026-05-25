package com.praktika.weatherhealth.data.mappers

import com.praktika.weatherhealth.data.dto.LocationDto
import com.praktika.weatherhealth.domain.model.Location

fun LocationDto.toDomain(): Location {
    return Location(
        latitude = latitude,
        longitude = longitude
    )
}

fun Location.toDto(): LocationDto {
    return LocationDto(
        latitude = latitude,
        longitude = longitude
    )
}