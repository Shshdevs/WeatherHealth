package com.praktika.weatherhealth.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class UserSettingsDto(
    val only_high_risk_notifications: Boolean = false,
    val allowed_notification_hours: AllowedNotificationHoursDto = AllowedNotificationHoursDto(),
    val symptoms_notify_about: List<String> = listOf(),
    val push_enabled: Boolean = true
)

