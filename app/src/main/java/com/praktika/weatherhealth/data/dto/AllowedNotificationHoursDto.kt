package com.praktika.weatherhealth.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class AllowedNotificationHoursDto(
    val from: String ="00:00",
    val to: String = "23:00"
)