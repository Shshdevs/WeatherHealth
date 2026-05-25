package com.praktika.weatherhealth.presentation.ui.custom

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.presentation.ui.theme.gray
import com.praktika.weatherhealth.presentation.ui.theme.purple
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.red
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor


@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    leadingIcon: Int? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    singleLine: Boolean = true,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions(),
    isError: Boolean = false,
    readOnly: Boolean = false,
    errorText: String? = null
) {
    Column(modifier = modifier) {
        if (label.isNotBlank()) {
            Text(
                text = label,
                color = if (!isError) titleTextColor.copy(0.8f) else red,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(start = 5.dp)

            )
            Spacer(Modifier.height(12.dp))
        }
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            placeholder = {
                Text(
                    text = placeholder,
                    color = gray
                )
            },
            leadingIcon = leadingIcon?.let {
                {
                    Icon(
                        painterResource(it),
                        contentDescription = null,
                    )
                }
            },
            trailingIcon = trailingIcon,
            singleLine = singleLine,
            visualTransformation = visualTransformation,
            keyboardOptions = keyboardOptions,
            isError = isError,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedLeadingIconColor = purpleMain,
                unfocusedLeadingIconColor = gray,
                focusedTrailingIconColor = purpleMain,
                unfocusedTrailingIconColor = gray,
                focusedBorderColor = purpleMain,
                unfocusedBorderColor = gray,
                cursorColor = purpleMain,
                focusedTextColor = purpleMain,
                unfocusedTextColor = gray,
                focusedContainerColor = whiteCardColor,
                unfocusedContainerColor = whiteCardColor,
                errorContainerColor = whiteCardColor,
                errorTextColor = red,
                errorBorderColor = red.copy(0.8f),
                errorLeadingIconColor = red,
                errorTrailingIconColor = red,
                selectionColors = TextSelectionColors(
                    purpleMain,
                    purpleMain.copy(0.1f)
                ),
                disabledTextColor = gray,
                disabledBorderColor = gray,
                disabledContainerColor = whiteCardColor,
                disabledPlaceholderColor = gray,
                disabledLeadingIconColor = gray,
                disabledTrailingIconColor = gray
            ),
            readOnly = readOnly,
            keyboardActions = keyboardActions
        )

        if (isError && errorText != null) {
            Spacer(Modifier.height(4.dp))
            Text(
                text = errorText,
                color = red,
                fontSize = 12.sp,
                modifier = Modifier
                    .padding(end = 5.dp)
                    .align(Alignment.End)
            )
        }
    }
}

@Composable
fun CustomTextField(
    value: TextFieldValue,
    onValueChange: (TextFieldValue) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    leadingIcon: Int? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    singleLine: Boolean = true,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions(),
    isError: Boolean = false,
    readOnly: Boolean = false,
    errorText: String? = null
) {
    Column(modifier = modifier) {
        Text(
            text = label,
            color = if(!isError) titleTextColor.copy(0.8f) else red,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(start = 5.dp)

        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            placeholder = {
                Text(
                    text = placeholder,
                    color = gray
                )
            },
            leadingIcon = leadingIcon?.let {
                {
                    Icon(
                        painterResource(it),
                        contentDescription = null,
                    )
                }
            },
            trailingIcon = trailingIcon,
            singleLine = singleLine,
            visualTransformation = visualTransformation,
            keyboardOptions = keyboardOptions,
            isError = isError,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedLeadingIconColor = purpleMain,
                unfocusedLeadingIconColor = gray,
                focusedTrailingIconColor = purpleMain,
                unfocusedTrailingIconColor = gray,
                focusedBorderColor = purpleMain,
                unfocusedBorderColor = gray,
                cursorColor = purpleMain,
                focusedTextColor = purpleMain,
                unfocusedTextColor = gray,
                focusedContainerColor = whiteCardColor,
                unfocusedContainerColor = whiteCardColor,
                errorContainerColor = whiteCardColor,
                errorTextColor = red,
                errorBorderColor = red.copy(0.8f),
                errorLeadingIconColor = red,
                errorTrailingIconColor = red,
                selectionColors = TextSelectionColors(
                    purpleMain,
                    purpleMain.copy(0.1f)
                ),
                disabledTextColor = gray,
                disabledBorderColor = gray,
                disabledContainerColor = whiteCardColor,
                disabledPlaceholderColor = gray,
                disabledLeadingIconColor = gray,
                disabledTrailingIconColor = gray
            ),
            readOnly = readOnly,
            keyboardActions = keyboardActions
        )

        if (isError && errorText != null) {
            Spacer(Modifier.height(4.dp))
            Text(
                text = errorText,
                color = red,
                fontSize = 12.sp,
                modifier = Modifier
                    .padding(end = 5.dp)
                    .align(Alignment.End)
            )
        }
    }
}