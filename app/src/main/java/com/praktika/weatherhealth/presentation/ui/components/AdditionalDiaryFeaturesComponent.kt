package com.praktika.weatherhealth.presentation.ui.components

import android.util.Log
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.enums.ActivityLevel
import com.praktika.weatherhealth.domain.extensions.toStringRes
import com.praktika.weatherhealth.presentation.ui.custom.CustomTextField
import com.praktika.weatherhealth.presentation.ui.custom.intTextFieldValue
import com.praktika.weatherhealth.presentation.ui.theme.gray
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdditionalDiaryFeaturesComponent(
    opened: Boolean,
    onOpenedChange: () -> Unit,
    pulse: Int,
    onPulseChange: (Int) -> Unit,
    sleepHours: Double,
    onSleepHoursChange: (Double) -> Unit,
    stressScore: Int,
    onStressScoreChange: (Int) -> Unit,
    activityLevel: ActivityLevel,
    onActivityLevelChange: (ActivityLevel) -> Unit,
    modifier: Modifier = Modifier,
) {
    val focus = LocalFocusManager.current
    var activityExpanded by remember { mutableStateOf(false) }

    var pulseText by remember {
        mutableStateOf(intTextFieldValue(pulse))
    }

    var stressScoreText by remember {
        mutableStateOf(intTextFieldValue(stressScore))
    }

    val formattedSleepHours = remember(sleepHours) {
        "%.1f".format(Locale.US, sleepHours)
    }

    var sleepHoursText by remember {
        mutableStateOf(
            TextFieldValue(
                text = formattedSleepHours,
                selection = TextRange(formattedSleepHours.length)
            )
        )
    }

    LaunchedEffect(pulse) {
        val newValue = intTextFieldValue(pulse)

        if (pulseText.text != newValue.text) {
            pulseText = newValue
        }
    }

    LaunchedEffect(stressScore) {
        val newValue = intTextFieldValue(stressScore)

        if (stressScoreText.text != newValue.text) {
            stressScoreText = newValue
        }
    }

    LaunchedEffect(sleepHours) {
        val text = "%.1f".format(Locale.US, sleepHours)

        sleepHoursText = TextFieldValue(
            text = text,
            selection = TextRange(
                if (sleepHours == 0.0) {
                    text.indexOf('.').takeIf { it >= 0 } ?: text.length
                } else {
                    text.length
                }
            )
        )
    }
    ElevatedCard(
        modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(whiteCardColor)
    ) {
        Column(
            Modifier
                .padding(20.dp)
                .animateContentSize()
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    stringResource(R.string.additional),
                    color = titleTextColor,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(Modifier.weight(1f))
                IconButton(onClick = onOpenedChange) {
                    Icon(
                        painterResource(R.drawable.next), "Open",
                        modifier = Modifier.rotate(
                            if (opened) -90f else 90f
                        )
                    )
                }
            }
            if (opened) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CustomTextField(
                        value = pulseText,
                        onValueChange = { newValue ->
                            val digits = newValue.text.filter { it.isDigit() }

                            if (digits.length <= 3) {
                                pulseText = newValue.copy(text = digits)

                                digits.toIntOrNull()?.let { value ->
                                    onPulseChange(value)
                                }

                                if (digits.isEmpty()) {
                                    onPulseChange(0)
                                }
                            }
                        },
                        label = stringResource(R.string.pulse),
                        placeholder = "72",
                        modifier = Modifier.weight(1f),
                        leadingIcon = R.drawable.heart_pulse,
                        trailingIcon = {
                            Text(
                                stringResource(R.string.beat_in_min),
                                modifier = Modifier.padding(end = 10.dp)
                            )
                        },
                        keyboardOptions = KeyboardOptions.Default.copy(
                            imeAction = ImeAction.Next,
                            keyboardType = KeyboardType.Number
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = {
                                focus.moveFocus(FocusDirection.Next)
                            }
                        ),
                        isError = pulse < 60,
                        errorText = ""
                    )

                    Log.d("sleepHours", sleepHours.toString())

                    CustomTextField(
                        value = sleepHoursText,
                        onValueChange = { newValue ->
                            val normalized = newValue.text.replace(',', '.')

                            if (normalized.isEmpty() || normalized == "." || normalized.matches(Regex("""\d{0,2}(\.\d?)?"""))) {
                                sleepHoursText = newValue.copy(text = normalized)

                                normalized.toDoubleOrNull()?.let { value ->
                                    onSleepHoursChange(value)
                                }
                            }

                        },
                        label = stringResource(R.string.sleepQuality),
                        placeholder = "8.0",
                        modifier = Modifier.weight(1f),
                        leadingIcon = R.drawable.moon,
                        trailingIcon = {
                            Text(
                                stringResource(R.string.hours),
                                modifier = Modifier.padding(end = 10.dp)
                            )
                        },
                        keyboardOptions = KeyboardOptions.Default.copy(
                            imeAction = ImeAction.Next,
                            keyboardType = KeyboardType.Decimal
                        ),
                        keyboardActions = KeyboardActions(onNext = { focus.moveFocus(FocusDirection.Next) }),
                    )
                }
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CustomTextField(
                        value = stressScoreText,
                        onValueChange = { newValue ->
                            val digits = newValue.text.filter { it.isDigit() }

                            if (digits.length <= 2) {
                                val value = digits.toIntOrNull()?.coerceIn(0, 10)

                                val finalText = when {
                                    digits.isEmpty() -> ""
                                    value != null -> value.toString()
                                    else -> digits
                                }

                                stressScoreText = newValue.copy(
                                    text = finalText,
                                    selection = TextRange(finalText.length)
                                )

                                onStressScoreChange(value ?: 0)
                            }
                        },
                        label = stringResource(R.string.stressScore),
                        placeholder = "0",
                        modifier = Modifier.weight(1f),
                        leadingIcon = R.drawable.flower,
                        trailingIcon = {
                            Text(
                                stringResource(R.string.of) + ' ' + 10,
                                modifier = Modifier.padding(end = 10.dp)
                            )
                        },
                        keyboardOptions = KeyboardOptions.Default.copy(
                            imeAction = ImeAction.Next,
                            keyboardType = KeyboardType.Number
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = {
                                focus.moveFocus(FocusDirection.Next)
                            }
                        ),
                        isError = false
                    )

                    ExposedDropdownMenuBox(
                        expanded = activityExpanded,
                        onExpandedChange = { activityExpanded = it },
                        modifier = Modifier.weight(1.5f)
                    ) {
                        CustomTextField(
                            value = stringResource(activityLevel.toStringRes()),
                            onValueChange = {},
                            label = stringResource(R.string.activity_level),
                            placeholder = stringResource(ActivityLevel.NONE.toStringRes()),
                            modifier = Modifier
                                .menuAnchor(
                                    type = ExposedDropdownMenuAnchorType.PrimaryNotEditable,
                                    enabled = true
                                )
                                .fillMaxWidth(),
                            readOnly = true,
                            leadingIcon = R.drawable.activity,
                            trailingIcon = {
                                Icon(
                                    painter = painterResource(R.drawable.next),
                                    contentDescription = "Open",
                                    modifier = Modifier.rotate(
                                        if (activityExpanded) -90f else 90f
                                    )
                                )
                            }
                        )

                        ExposedDropdownMenu(
                            expanded = activityExpanded,
                            onDismissRequest = { activityExpanded = false }
                        ) {
                            ActivityLevel.entries.forEach { level ->
                                DropdownMenuItem(
                                    text = {
                                        Text(stringResource(level.toStringRes()))
                                    },
                                    onClick = {
                                        onActivityLevelChange(level)
                                        activityExpanded = false
                                    },
                                    leadingIcon = null,
                                    colors = MenuDefaults.itemColors(
                                        textColor = gray,
                                        leadingIconColor = gray
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

