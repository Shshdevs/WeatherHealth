package com.praktika.weatherhealth.data.mappers

import com.praktika.weatherhealth.data.dto.AllowedNotificationHoursDto
import com.praktika.weatherhealth.domain.model.AllowedNotificationHours

fun AllowedNotificationHoursDto.toDomain(): AllowedNotificationHours {
    return AllowedNotificationHours(
        from = from,
        to = to
    )
}

fun AllowedNotificationHours.toDto(): AllowedNotificationHoursDto {
    return AllowedNotificationHoursDto(
        from = from,
        to = to
    )
}