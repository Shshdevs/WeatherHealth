package com.praktika.weatherhealth.presentation.model

import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import com.praktika.weatherhealth.domain.enums.Symptom
import com.praktika.weatherhealth.domain.model.UserSettings

data class NotificationsSettingsCardUiModel(
    val searchSymptomsQuery: String = "",
    val symptomsExpanded: Boolean = false,

    val onlyHighRiskNotifications: Boolean = false,
    val allowedNotificationHoursTo: TextFieldValue = TextFieldValue("23:00"),
    val allowedNotificationHoursFrom: TextFieldValue = TextFieldValue("00:00"),
    val symptomsNotifyAbout: List<Symptom> = emptyList(),
    val pushEnabled: Boolean = false,
) {
    fun checkTimeRegex(): Boolean {
        val timeRegex = Regex("^([01]\\d|2[0-3]):[0-5]\\d$")

        return timeRegex.matches(allowedNotificationHoursFrom.text) &&
                timeRegex.matches(allowedNotificationHoursTo.text)
    }

    fun formatTime(value: TextFieldValue): TextFieldValue {
        val oldText = value.text
        val cursor = value.selection.start.coerceIn(0, oldText.length)

        val digitsBeforeCursor = oldText
            .take(cursor)
            .count { it.isDigit() }
            .coerceAtMost(4)

        val digits = oldText
            .filter { it.isDigit() }
            .take(4)

        val formatted = buildString {
            digits.forEachIndexed { index, char ->
                append(char)

                if (index == 1) {
                    append(':')
                }
            }
        }

        val newCursor = cursorPositionByDigitCountForTime(
            formatted = formatted,
            digitCount = digitsBeforeCursor
        )

        return TextFieldValue(
            text = formatted,
            selection = TextRange(newCursor)
        )
    }

    private fun cursorPositionByDigitCountForTime(
        formatted: String,
        digitCount: Int,
    ): Int {
        if (digitCount <= 0) return 0

        var digitsSeen = 0

        formatted.forEachIndexed { index, char ->
            if (char.isDigit()) {
                digitsSeen++

                if (digitsSeen == digitCount) {
                    val nextIndex = index + 1

                    return if (
                        nextIndex < formatted.length &&
                        formatted[nextIndex] == ':'
                    ) {
                        nextIndex + 1
                    } else {
                        nextIndex
                    }
                }
            }
        }

        return formatted.length
    }
    companion object {
        fun fromUserSettings(userSettings: UserSettings) = NotificationsSettingsCardUiModel(
            onlyHighRiskNotifications = userSettings.onlyHighRiskNotifications,
            allowedNotificationHoursTo = TextFieldValue(userSettings.allowedNotificationHours.to),
            allowedNotificationHoursFrom = TextFieldValue(userSettings.allowedNotificationHours.from),
            symptomsNotifyAbout = userSettings.symptomsNotifyAbout,
            pushEnabled = userSettings.pushEnabled
        )
    }
}