package com.praktika.weatherhealth.presentation.ui.cards

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.enums.Symptom
import com.praktika.weatherhealth.domain.extensions.getDrawable
import com.praktika.weatherhealth.domain.extensions.toStringRes
import com.praktika.weatherhealth.presentation.events.NotificationsSettingsCardEvents
import com.praktika.weatherhealth.presentation.model.NotificationsSettingsCardUiModel
import com.praktika.weatherhealth.presentation.ui.custom.CustomTextField
import com.praktika.weatherhealth.presentation.ui.custom.DismissableCardFrame
import com.praktika.weatherhealth.presentation.ui.custom.YesNoToggle
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteBackground
import com.praktika.weatherhealth.presentation.ui.widgets.SelectSymptomChip

@Composable
fun NotificationsSettingsCard(
    onDismiss: () -> Unit,
    uiModel: NotificationsSettingsCardUiModel,
    onEvent: (NotificationsSettingsCardEvents) -> Unit,
) {
    val focusRequester = LocalFocusManager.current
    DismissableCardFrame(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 100.dp),
        paddingValues = PaddingValues(20.dp),
        onDismissRequest = onDismiss,
        content = {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            stringResource(R.string.notifications_settings_show_push),
                            color = titleTextColor,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.width(220.dp)
                        )

                        Spacer(Modifier.weight(1f))
                        YesNoToggle(
                            uiModel.pushEnabled,
                            { onEvent(NotificationsSettingsCardEvents.OnPushEnabled(it)) },
                            shape = CircleShape, modifier = Modifier,
                            textSize = 14.sp,
                            height = 28.dp
                        )
                    }
                }
                item {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            stringResource(R.string.notifications_settings_show_high_risk_push_only),
                            color = titleTextColor,
                            fontSize = 14.sp,
                            modifier = Modifier.width(220.dp)
                        )

                        Spacer(Modifier.weight(1f))
                        YesNoToggle(
                            uiModel.onlyHighRiskNotifications,
                            {
                                onEvent(
                                    NotificationsSettingsCardEvents.OnChangeOnlyHighRiskNotifications(
                                        it
                                    )
                                )
                            },
                            textSize = 14.sp,
                            height = 28.dp,
                            shape = CircleShape, modifier = Modifier
                        )
                    }
                }
                item {
                    Text(
                        stringResource(R.string.notifications_settings_allowed_hours),
                        color = titleTextColor,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                item {
                    Text(
                        stringResource(R.string.notifications_settings_allowed_hours_desc),
                        color = secondaryTextColor,
                        fontSize = 14.sp,
                    )
                }

                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        CustomTextField(
                            uiModel.allowedNotificationHoursFrom,
                            onValueChange = {
                                onEvent(
                                    NotificationsSettingsCardEvents.OnChangeAllowedNotificationsTimeFrom(
                                        it
                                    )
                                )
                            },
                            label = stringResource(R.string.notifications_settings_allowed_hours_from),
                            placeholder = "00:00",
                            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f)
                        )
                        CustomTextField(
                            uiModel.allowedNotificationHoursTo,
                            onValueChange = {
                                onEvent(
                                    NotificationsSettingsCardEvents.OnChangeAllowedNotificationsTimeTo(
                                        it
                                    )
                                )
                            },
                            label = stringResource(R.string.notifications_settings_allowed_hours_to),
                            placeholder = "23:00",
                            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                item {
                    Row {
                        Column(Modifier.width(220.dp)) {
                            Text(
                                stringResource(R.string.notifications_settings_show_symptoms),
                                color = titleTextColor,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(Modifier.height(5.dp))
                            Text(
                                stringResource(R.string.notifications_settings_show_symptoms_desc),
                                color = secondaryTextColor,
                                fontSize = 14.sp,
                            )
                        }
                        Spacer(Modifier.weight(1f))
                        IconButton(
                            onClick = { onEvent(NotificationsSettingsCardEvents.OnChangeSymptomsExpanded) },
                        ) {
                            Icon(
                                painterResource(R.drawable.next),
                                "Expand symptoms",
                                tint = titleTextColor,
                                modifier = Modifier.rotate(
                                    if (!uiModel.symptomsExpanded) 90f
                                    else -90f
                                )
                            )
                        }
                    }
                }

                item {
                    CustomTextField(
                        uiModel.searchSymptomsQuery,
                        onValueChange = {
                            onEvent(
                                NotificationsSettingsCardEvents.OnChangeSearchSymptomsQuery(
                                    it
                                )
                            )
                        },
                        label = "",
                        placeholder = stringResource(R.string.notifications_settings_search_symptoms),
                        keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(onSearch = { focusRequester.clearFocus() })
                    )

                }
                item {
                    FlowRow(
                        Modifier.fillMaxWidth().animateContentSize(),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        maxLines = if (uiModel.symptomsExpanded) 7 else 1
                    ) {
                        Symptom.entries.filter { symptom ->
                            stringResource(symptom.toStringRes()).lowercase().contains(uiModel.searchSymptomsQuery)
                        }
                            .sortedByDescending { symptom -> symptom in uiModel.symptomsNotifyAbout }
                            .forEach { symptom ->
                                SelectSymptomChip(
                                    symptom.getDrawable(),
                                    stringResource(symptom.toStringRes()),
                                    selected = symptom in uiModel.symptomsNotifyAbout,
                                    onClick = {
                                        if (symptom in uiModel.symptomsNotifyAbout) {
                                            onEvent(
                                                NotificationsSettingsCardEvents.OnChangeSymptomsToNotifyAbout(
                                                    uiModel.symptomsNotifyAbout - symptom
                                                )
                                            )
                                        } else {
                                            onEvent(
                                                NotificationsSettingsCardEvents.OnChangeSymptomsToNotifyAbout(
                                                    uiModel.symptomsNotifyAbout + symptom
                                                )
                                            )
                                        }
                                    }
                                )
                            }
                    }
                }

                item {
                    Button(
                        onClick = { onEvent(NotificationsSettingsCardEvents.OnSubmit) },
                        colors = ButtonDefaults.buttonColors(purpleMain, whiteBackground),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(painterResource(R.drawable.save), "Submit")
                        Spacer(Modifier.width(10.dp))
                        Text(stringResource(R.string.onboarding_form_commit))
                    }
                }

                item{
                    Spacer(Modifier.height(40.dp))
                }
            }
        }
    )
}