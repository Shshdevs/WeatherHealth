package com.praktika.weatherhealth.data.mappers

import com.praktika.weatherhealth.data.dto.PredictionPeriodDto
import com.praktika.weatherhealth.domain.model.PredictionPeriod


fun PredictionPeriodDto.toDomain(): PredictionPeriod {
    return PredictionPeriod(
        fromHour = fromHour,
        toHour = toHour,
        timeOfDay = timeOfDay.toTimeOfDay()
    )
}

fun PredictionPeriod.toDto(): PredictionPeriodDto {
    return PredictionPeriodDto(
        fromHour = fromHour,
        toHour = toHour,
        timeOfDay = timeOfDay.name
    )
}