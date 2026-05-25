package com.praktika.weatherhealth.domain.model

import com.praktika.weatherhealth.domain.enums.Symptom

data class UserSettings(
    val onlyHighRiskNotifications: Boolean = false,
    val allowedNotificationHours: AllowedNotificationHours =
        AllowedNotificationHours(),
    val symptomsNotifyAbout: List<Symptom> = emptyList(),
    val pushEnabled: Boolean = true
)