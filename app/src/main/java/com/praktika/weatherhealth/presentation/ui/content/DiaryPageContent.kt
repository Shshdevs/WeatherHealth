package com.praktika.weatherhealth.presentation.ui.content

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.extensions.monthStringRes
import com.praktika.weatherhealth.domain.state.UiState
import com.praktika.weatherhealth.presentation.events.DiaryPageEvents
import com.praktika.weatherhealth.presentation.model.DiaryDaily
import com.praktika.weatherhealth.presentation.model.DiaryPageUiModel
import com.praktika.weatherhealth.presentation.ui.cards.DiaryEntryCardItem
import com.praktika.weatherhealth.presentation.ui.components.CalendarRowComponent
import com.praktika.weatherhealth.presentation.ui.components.DaySummaryComponent
import com.praktika.weatherhealth.presentation.ui.components.ErrorCardComponent
import com.praktika.weatherhealth.presentation.ui.components.LoadingComponent
import com.praktika.weatherhealth.presentation.ui.components.NoEntriesInFutureComponent
import com.praktika.weatherhealth.presentation.ui.components.NoEntriesInPastComponent
import com.praktika.weatherhealth.presentation.ui.components.NoEntriesTodayComponent
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiaryPageContent(uiModel: DiaryPageUiModel, onEvent: (DiaryPageEvents) -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .background(whiteBackground)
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
                        stringResource(R.string.your_entries) + ", " + uiModel.selectedDate.day + ' ' + stringResource(
                            uiModel.selectedDate.monthStringRes()
                        ),
                        color = secondaryTextColor,
                        fontSize = 14.sp
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                whiteBackground,
                titleContentColor = titleTextColor
            )
        )
        CalendarRowComponent(
            weekDays = uiModel.weekDays,
            onNextWeek = { onEvent(DiaryPageEvents.OnNextWeekClick) },
            onPreviousWeek = { onEvent(DiaryPageEvents.OnPreviousWeekClick) },
            onDateClick = { onEvent(DiaryPageEvents.OnDateClick(it)) },
            modifier = Modifier.scale(0.95f)
        )
        when (uiModel.diariesDaily) {
            is UiState.Error -> {
                ErrorCardComponent(
                    { onEvent(DiaryPageEvents.OnRetry) },
                    Modifier.align(Alignment.CenterHorizontally)
                )
            }

            UiState.Loading -> {
                LoadingComponent(Modifier.align(Alignment.CenterHorizontally))
            }

            is UiState.Success<List<DiaryDaily>> -> {
                val selectedDiaryDaily =
                    uiModel.diariesDaily.data.firstOrNull { it.localDate == uiModel.selectedDate.toString() }
                LazyColumn {
                    selectedDiaryDaily?.let { diaryDaily ->
                        item { DaySummaryComponent(diaryDaily, modifier = Modifier.scale(0.95f)) }

                        items(diaryDaily.entries) { entry ->
                            DiaryEntryCardItem(entry, Modifier.scale(0.95f))
                        }
                    }
                    if (selectedDiaryDaily == null) {
                        val selectedUiCalendarDay = uiModel.weekDays.firstOrNull { it.isSelected }
                        item {
                            if (selectedUiCalendarDay?.isToday == true) {
                                NoEntriesTodayComponent(
                                    { onEvent(DiaryPageEvents.OnNavigateCreateEntry) },
                                    Modifier.scale(0.95f)
                                )
                            } else if (selectedUiCalendarDay?.isFuture == true) {
                                NoEntriesInFutureComponent(Modifier.scale(0.95f))
                            } else {
                                NoEntriesInPastComponent(Modifier.scale(0.95f))
                            }
                        }
                    }
                }


            }
        }
    }
}