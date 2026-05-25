package com.praktika.weatherhealth.domain.model

data class AllowedNotificationHours(
    val from: String = "00:00",
    val to: String = "23:00"
)