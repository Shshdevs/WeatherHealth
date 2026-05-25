package com.praktika.weatherhealth.presentation.events

import androidx.compose.ui.text.input.TextFieldValue
import com.praktika.weatherhealth.domain.enums.Symptom

sealed class NotificationsSettingsCardEvents : ProfilePageEvents() {
    object OnChangeSymptomsExpanded: NotificationsSettingsCardEvents()
    data class OnChangeSearchSymptomsQuery(val query: String) : NotificationsSettingsCardEvents()
    data class OnChangeOnlyHighRiskNotifications(val enabled: Boolean) :
        NotificationsSettingsCardEvents()

    data class OnPushEnabled(val enabled: Boolean) : NotificationsSettingsCardEvents()
    data class OnChangeAllowedNotificationsTimeFrom(val from: TextFieldValue) :
        NotificationsSettingsCardEvents()

    data class OnChangeAllowedNotificationsTimeTo(val to: TextFieldValue) :
        NotificationsSettingsCardEvents()

    data class OnChangeSymptomsToNotifyAbout(val symptoms: List<Symptom>) :
        NotificationsSettingsCardEvents()

    object OnSubmit : NotificationsSettingsCardEvents()

}