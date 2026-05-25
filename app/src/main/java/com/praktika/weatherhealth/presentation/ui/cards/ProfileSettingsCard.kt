package com.praktika.weatherhealth.presentation.ui.cards

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.enums.UserHealthCategory
import com.praktika.weatherhealth.domain.extensions.toStringRes
import com.praktika.weatherhealth.presentation.events.ProfileSettingsCardEvents
import com.praktika.weatherhealth.presentation.model.ProfileSettingsCardUiModel
import com.praktika.weatherhealth.presentation.ui.custom.CustomTextField
import com.praktika.weatherhealth.presentation.ui.custom.DismissableCardFrame
import com.praktika.weatherhealth.presentation.ui.custom.DottedProgressSlider
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.whiteBackground
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileSettingsCard(
    onDismiss: () -> Unit,
    uiModel: ProfileSettingsCardUiModel,
    onEvent: (ProfileSettingsCardEvents) -> Unit,
) {
    val focusRequester = LocalFocusManager.current
    DismissableCardFrame(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 200.dp),
        paddingValues = PaddingValues(20.dp),
        onDismissRequest = onDismiss,
        content = {
            CustomTextField(
                uiModel.name,
                onValueChange = { onEvent(ProfileSettingsCardEvents.OnNameChanged(it)) },
                label = stringResource(R.string.onboarding_form_your_name),
                placeholder = stringResource(R.string.onboarding_form_your_name_placeholder),
                leadingIcon = R.drawable.profile,
                keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Next),
                keyboardActions = KeyboardActions(onNext = { focusRequester.moveFocus(FocusDirection.Down) }),
                isError = uiModel.isNameError,
                errorText = stringResource(R.string.onboarding_form_your_name_max_length_error),
            )

            CustomTextField(
                uiModel.birthDate,
                onValueChange = { onEvent(ProfileSettingsCardEvents.OnBirthDateChange(it)) },
                label = stringResource(R.string.onboarding_form_your_birth_date),
                placeholder = "01.01.2026",
                leadingIcon = R.drawable.cake,
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number, imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(onDone = { focusRequester.clearFocus()}),
            )

            ExposedDropdownMenuBox(
                expanded = uiModel.dropDownMenuExposed,
                onExpandedChange = { onEvent(ProfileSettingsCardEvents.OnChangeCategoryDropDownExpanded) },
            ) {
                CustomTextField(
                    stringResource(uiModel.healthCategory.toStringRes()),
                    onValueChange = {},
                    label = stringResource(R.string.onboarding_form_health_category),
                    placeholder = "01.01.2026",
                    leadingIcon = R.drawable.activity,
                    readOnly = true,
                    modifier = Modifier.menuAnchor(
                        ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                        true
                    )
                )
                ExposedDropdownMenu(
                    expanded = uiModel.dropDownMenuExposed,
                    onDismissRequest = { onEvent(ProfileSettingsCardEvents.OnChangeCategoryDropDownExpanded) },
                    containerColor = whiteCardColor
                ) {
                    UserHealthCategory.entries.forEach { category ->
                        DropdownMenuItem(
                            text = { Text(stringResource(category.toStringRes())) },
                            onClick = {
                                onEvent(
                                    ProfileSettingsCardEvents.OnSelectUserHealthCategory(
                                        category
                                    )
                                )
                            },
                            colors = MenuDefaults.itemColors(
                                textColor = purpleMain
                            )
                        )
                    }
                }
            }

            Column {
                Text(
                    text = stringResource(R.string.onboarding_form_meteosensitivity),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(start = 5.dp),
                    color = purpleMain
                )
                Spacer(Modifier.height(12.dp))

                DottedProgressSlider(
                    value = uiModel.meteosensitivityScore,
                    onValueChange = { onEvent(ProfileSettingsCardEvents.OnMeteosensitivityChange(it)) }
                )
            }
            Button(
                onClick = { onEvent(ProfileSettingsCardEvents.OnSubmit) },
                colors = ButtonDefaults.buttonColors(purpleMain, whiteBackground),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp)
            ) {
                Icon(painterResource(R.drawable.save), "Submit")
                Spacer(Modifier.width(10.dp))
                Text(stringResource(R.string.onboarding_form_commit))
            }
        }
    )
}
