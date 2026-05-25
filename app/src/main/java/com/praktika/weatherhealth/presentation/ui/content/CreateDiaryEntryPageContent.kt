package com.praktika.weatherhealth.presentation.ui.content

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.model.DiaryDateInfo.Companion.day
import com.praktika.weatherhealth.domain.model.DiaryDateInfo.Companion.monthStringRes
import com.praktika.weatherhealth.domain.model.DiaryDateInfo.Companion.weekDayRes
import com.praktika.weatherhealth.domain.model.DiaryDateInfo.Companion.year
import com.praktika.weatherhealth.presentation.events.CreateDiaryEntryPageEvents
import com.praktika.weatherhealth.presentation.model.CreateDiaryEntryPageUiModel
import com.praktika.weatherhealth.presentation.ui.alerts.LoadingDialogAlert
import com.praktika.weatherhealth.presentation.ui.components.AdditionalDiaryFeaturesComponent
import com.praktika.weatherhealth.presentation.ui.components.CoffeeADayComponent
import com.praktika.weatherhealth.presentation.ui.components.MoodFaceComponent
import com.praktika.weatherhealth.presentation.ui.components.SelectSymptomsComponent
import com.praktika.weatherhealth.presentation.ui.components.TookAPillComponent
import com.praktika.weatherhealth.presentation.ui.components.WaterADayComponent
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteBackground
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import com.praktika.weatherhealth.presentation.ui.widgets.DateTimePill

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateDiaryEntryPageContent(
    uiModel: CreateDiaryEntryPageUiModel,
    onEvent: (CreateDiaryEntryPageEvents) -> Unit,
) {
    Box {
        Column(
            Modifier
                .fillMaxSize()
                .background(whiteBackground),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TopAppBar(
                title = {
                    Column(
                        Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            stringResource(R.string.diary),
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 18.sp
                        )
                        Text(
                            stringResource(R.string.condition_note),
                            color = secondaryTextColor,
                            fontSize = 14.sp
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { onEvent(CreateDiaryEntryPageEvents.OnGoBack) }) {
                        Icon(
                            painterResource(R.drawable.next),
                            "Back",
                            modifier = Modifier.rotate(180f)
                        )
                    }
                },
                actions = {
                    Box(Modifier.size(40.dp))
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    whiteBackground,
                    titleContentColor = titleTextColor
                )
            )
            DateTimePill(uiModel.dateInfo.let {
                "${it.day} ${stringResource(it.monthStringRes)} ${it.year}, ${
                    stringResource(
                        it.weekDayRes
                    )
                }"
            }, uiModel.dateInfo.localTime)
            LazyColumn(Modifier.fillMaxSize()) {
                item {
                    MoodFaceComponent(
                        uiModel.diaryEntry.wellbeingScore,
                        { onEvent(CreateDiaryEntryPageEvents.OnChangeWellbeingScore(it)) },
                        modifier = Modifier.scale(0.95f)
                    )
                }

                item {
                    WaterADayComponent(
                        uiModel.diaryEntry.waterLiters,
                        { onEvent(CreateDiaryEntryPageEvents.OnWaterChange(it)) },
                        modifier = Modifier.scale(0.95f)
                    )
                }

                item {
                    CoffeeADayComponent(
                        uiModel.diaryEntry.caffeineCups,
                        { onEvent(CreateDiaryEntryPageEvents.OnCoffeeCupsChange(it)) },
                        modifier = Modifier.scale(0.95f)
                    )
                }

                item {
                    SelectSymptomsComponent(
                        uiModel.openSymptoms,
                        uiModel.diaryEntry.symptoms,
                        { onEvent(CreateDiaryEntryPageEvents.OnSymptomsChange(it)) },
                        onOpenedChange = { onEvent(CreateDiaryEntryPageEvents.OnOpenSymptoms) },
                        modifier = Modifier.scale(0.95f)
                    )
                }

                item {
                    TookAPillComponent(
                        tookAPill = uiModel.diaryEntry.medicationsTaken,
                        onChange = { onEvent(CreateDiaryEntryPageEvents.OnChangeMedicationsTaken(it)) },
                        modifier = Modifier.scale(0.95f)
                    )
                }

                item {
                    AdditionalDiaryFeaturesComponent(
                        opened = uiModel.openAdditionalFeatures,
                        onOpenedChange = { onEvent(CreateDiaryEntryPageEvents.OnOpenAdditional) },
                        pulse = uiModel.diaryEntry.pulse ?: 72,
                        onPulseChange = { onEvent(CreateDiaryEntryPageEvents.OnPulseChange(it)) },
                        sleepHours = uiModel.diaryEntry.sleepHours,
                        onSleepHoursChange = {
                            onEvent(
                                CreateDiaryEntryPageEvents.OnSleepHoursChange(
                                    it
                                )
                            )
                        },
                        stressScore = uiModel.diaryEntry.stressScore,
                        onStressScoreChange = {
                            onEvent(
                                CreateDiaryEntryPageEvents.OnStressScoreChange(
                                    it
                                )
                            )
                        },
                        activityLevel = uiModel.diaryEntry.activityLevel,
                        onActivityLevelChange = {
                            onEvent(
                                CreateDiaryEntryPageEvents.OnActivityLevelChange(
                                    it
                                )
                            )
                        },
                        modifier = Modifier.scale(0.95f)
                    )
                }
                item {
                    Spacer(Modifier.height(100.dp))
                }
            }
        }

        Button(
            onClick = { onEvent(CreateDiaryEntryPageEvents.OnSave) },
            colors = ButtonDefaults.buttonColors(purpleMain, whiteCardColor),
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
                .align(Alignment.BottomCenter)
        ) {
            Text(stringResource(R.string.save_note))
            Spacer(Modifier.width(5.dp))
            Icon(painterResource(R.drawable.save), "Save", modifier = Modifier.scale(0.95f))
        }
        LoadingDialogAlert(uiModel.showLoading)
    }
}