package com.praktika.weatherhealth.presentation.ui.content

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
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
import com.praktika.weatherhealth.presentation.events.OnboardingFormEvents
import com.praktika.weatherhealth.presentation.model.OnboardingFormUiModel
import com.praktika.weatherhealth.presentation.ui.alerts.LoadingDialogAlert
import com.praktika.weatherhealth.presentation.ui.custom.CustomTextField
import com.praktika.weatherhealth.presentation.ui.custom.DottedProgressSlider
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteBackground
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingFormContent(
    uiModel: OnboardingFormUiModel,
    onEvent: (OnboardingFormEvents) -> Unit,
) {
    val focusRequester = LocalFocusManager.current

    Column(Modifier.background(whiteBackground)) {
        TopAppBar(
            title = {
                Column(
                    Modifier
                        .fillMaxWidth()
                        .padding(end = 10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        stringResource(R.string.onboarding_form_title),
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp
                    )
                    Text(
                        stringResource(R.string.onboarding_form_title_desc),
                        color = secondaryTextColor,
                        fontSize = 14.sp
                    )
                }
            }, colors = TopAppBarDefaults.topAppBarColors(
                whiteBackground, titleContentColor = titleTextColor
            )
        )

        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
            CustomTextField(
                uiModel.name,
                onValueChange = { onEvent(OnboardingFormEvents.OnNameChanged(it)) },
                label = stringResource(R.string.onboarding_form_your_name),
                placeholder = stringResource(R.string.onboarding_form_your_name_placeholder),
                leadingIcon = R.drawable.profile,
                keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Next),
                keyboardActions = KeyboardActions(onNext = { focusRequester.moveFocus(FocusDirection.Down) }),
                isError = uiModel.isNameError,
                errorText = stringResource(R.string.onboarding_form_your_name_max_length_error),
            )

            CustomTextField(
                uiModel.dateBirth,
                onValueChange = { onEvent(OnboardingFormEvents.OnBirthDateChange(it)) },
                label = stringResource(R.string.onboarding_form_your_birth_date),
                placeholder = "01.01.2026",
                leadingIcon = R.drawable.cake,
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number, imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(onDone = { focusRequester.clearFocus() }),
            )

            ExposedDropdownMenuBox(
                expanded = uiModel.categoryDropDownExpanded,
                onExpandedChange = { onEvent(OnboardingFormEvents.OnChangeCategoryDropDownExpanded) },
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
                    expanded = uiModel.categoryDropDownExpanded,
                    onDismissRequest = { onEvent(OnboardingFormEvents.OnChangeCategoryDropDownExpanded) },
                    containerColor = whiteCardColor
                ) {
                    UserHealthCategory.entries.forEach { category ->
                        DropdownMenuItem(
                            text = { Text(stringResource(category.toStringRes())) },
                            onClick = {
                                onEvent(
                                    OnboardingFormEvents.OnSelectUserHealthCategory(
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
                    onValueChange = { onEvent(OnboardingFormEvents.OnMeteosensitivityChange(it)) }
                )
            }
            Button(
                onClick = { onEvent(OnboardingFormEvents.OnSubmit) },
                colors = ButtonDefaults.buttonColors(purpleMain, whiteBackground),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp)
            ) {
                Icon(painterResource(R.drawable.save), "Submit")
                Spacer(Modifier.width(10.dp))
                Text(stringResource(R.string.onboarding_form_commit))
            }
        }
    }
    LoadingDialogAlert(uiModel.showLoading)
}