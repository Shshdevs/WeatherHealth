package com.praktika.weatherhealth.presentation.model

import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue
import com.praktika.weatherhealth.domain.enums.UserHealthCategory
import com.praktika.weatherhealth.domain.model.User
import kotlinx.datetime.LocalDate
import kotlinx.datetime.format
import kotlinx.datetime.format.Padding
import kotlinx.datetime.format.char

data class ProfileSettingsCardUiModel(
    var name: String = "",
    var birthDate: TextFieldValue = TextFieldValue(),
    var healthCategory: UserHealthCategory = UserHealthCategory.GENERAL,
    var meteosensitivityScore: Int = 0,
    val dropDownMenuExposed: Boolean = false,
    val isNameError: Boolean = false,
) {

    fun checkBirthDateRegex(): Boolean {
        val birthDateRegex = Regex(
            "^(0[1-9]|[12]\\d|3[01])\\.(0[1-9]|1[0-2])\\.\\d{4}$"
        )
        return birthDateRegex.matches(birthDate.text)
    }

    fun formatBirthDate(value: TextFieldValue): TextFieldValue {
        val oldText = value.text
        val cursor = value.selection.start.coerceIn(0, oldText.length)

        val digitsBeforeCursor = oldText
            .take(cursor)
            .count { it.isDigit() }
            .coerceAtMost(8)

        val digits = oldText
            .filter { it.isDigit() }
            .take(8)

        val formatted = buildString {
            digits.forEachIndexed { index, char ->
                append(char)

                if (index == 1 || index == 3) {
                    append('.')
                }
            }
        }

        val newCursor = cursorPositionByDigitCount(
            formatted = formatted,
            digitCount = digitsBeforeCursor
        )

        return TextFieldValue(
            text = formatted,
            selection = TextRange(newCursor)
        )
    }

    private fun cursorPositionByDigitCount(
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
                        formatted[nextIndex] == '.'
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

    companion object{
        fun fromUser(user: User)  = ProfileSettingsCardUiModel(
            name = user.name,
            birthDate = TextFieldValue(
                user.birthDate?.format(LocalDate.Companion.Format {
                    day(padding = Padding.ZERO)
                    char('.')
                    monthNumber()
                    char('.')
                    year()
                }) ?: ""
            ),
            healthCategory = user.healthCategory,
            meteosensitivityScore = user.meteosensitivityScore
        )
    }
}