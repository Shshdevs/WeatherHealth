package com.praktika.weatherhealth.presentation.ui.custom

import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue

fun intTextFieldValue(value: Int): TextFieldValue {
    val text = value.toString()

    return TextFieldValue(
        text = text,
        selection = TextRange(
            if (value == 0) 1 else text.length
        )
    )
}