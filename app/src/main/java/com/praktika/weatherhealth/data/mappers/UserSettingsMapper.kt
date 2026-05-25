package com.praktika.weatherhealth.data.mappers

import com.praktika.weatherhealth.data.dto.UserSettingsDto
import com.praktika.weatherhealth.domain.enums.Symptom
import com.praktika.weatherhealth.domain.model.UserSettings

fun UserSettingsDto.toDomain(): UserSettings {
    return UserSettings(
        onlyHighRiskNotifications = only_high_risk_notifications,
        allowedNotificationHours = allowed_notification_hours.toDomain(),
        symptomsNotifyAbout = symptoms_notify_about.mapNotNull { it.toSymptomOrNull()},
        pushEnabled = push_enabled
    )
}

fun UserSettings.toDto(): UserSettingsDto {
    return UserSettingsDto(
        only_high_risk_notifications = onlyHighRiskNotifications,
        allowed_notification_hours = allowedNotificationHours.toDto(),
        symptoms_notify_about = symptomsNotifyAbout.map { it.name },
        push_enabled = pushEnabled
    )
}
