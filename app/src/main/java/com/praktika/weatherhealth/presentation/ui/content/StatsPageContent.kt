package com.praktika.weatherhealth.presentation.ui.content

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.model.UserMlModel
import com.praktika.weatherhealth.domain.model.UserStats
import com.praktika.weatherhealth.domain.state.UiState
import com.praktika.weatherhealth.presentation.events.UserStatsPageEvents
import com.praktika.weatherhealth.presentation.model.UserStatsPageUiModel
import com.praktika.weatherhealth.presentation.ui.components.ErrorCardComponent
import com.praktika.weatherhealth.presentation.ui.components.LoadingComponent
import com.praktika.weatherhealth.presentation.ui.components.PersonalTriggersComponent
import com.praktika.weatherhealth.presentation.ui.components.ProfileUserModelComponent
import com.praktika.weatherhealth.presentation.ui.components.RegularSymptomsComponent
import com.praktika.weatherhealth.presentation.ui.components.StatsSummaryComponent
import com.praktika.weatherhealth.presentation.ui.components.WellbeingChartCardComponent
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteBackground
import com.praktika.weatherhealth.presentation.ui.widgets.RoundTabRow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatsPageContent(uiModel: UserStatsPageUiModel, onEvent: (UserStatsPageEvents) -> Unit) {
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
                        stringResource(R.string.stats),
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp
                    )
                    Text(
                        stringResource(R.string.stats_subtitle),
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
        when (uiModel.userStats) {
            is UiState.Error -> {
                Column(
                    Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    ErrorCardComponent(
                        { onEvent(UserStatsPageEvents.OnRetry) },
                        Modifier.scale(0.95f)
                    )
                }
            }

            UiState.Loading -> {
                LoadingComponent(
                    Modifier
                        .fillMaxSize()
                        .scale(0.95f)
                )
            }

            is UiState.Success<UserStats> -> {

                LazyColumn {
                    item{
                        Box(Modifier.padding(20.dp)){
                            RoundTabRow(
                                listOf(
                                    R.string.stats_seven_days,
                                    R.string.stats_thirty_days
                                ).map { stringResource(it) },
                                selectedIndex = if (uiModel.chartPeriod == 7) 0 else 1,
                                onSelect = { onEvent(UserStatsPageEvents.OnChartPeriodSelected(if (it == 0) 7 else 30)) },
                                modifier = Modifier
                                    .fillMaxWidth()

                            )
                        }
                    }
                    item {
                        WellbeingChartCardComponent(
                            uiModel.chartPoints,
                            uiModel.chartPeriod,
                            Modifier.scale(0.95f)
                        )
                    }
                    if (uiModel.userStats.data.ratedRiskReasons.isNotEmpty()) {
                        item {
                            PersonalTriggersComponent(
                                uiModel.userStats.data.ratedRiskReasons,
                                Modifier.scale(0.95f)
                            )
                        }
                    }
                    if (uiModel.userStats.data.symptomsRated.isNotEmpty()) {
                        item {
                            RegularSymptomsComponent(
                                uiModel.userStats.data.symptomsRated,
                                Modifier.scale(0.95f)
                            )
                        }
                    }
                    item {
                        when (uiModel.mlModel) {
                            is UiState.Error -> {
                                Column(
                                    Modifier.fillMaxSize(),
                                    verticalArrangement = Arrangement.Center,
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    ErrorCardComponent(
                                        { onEvent(UserStatsPageEvents.OnRetryLoadModel) },
                                        Modifier.scale(0.95f)
                                    )
                                }
                            }

                            UiState.Loading -> {
                                LoadingComponent(Modifier.scale(0.95f))
                            }

                            is UiState.Success<UserMlModel> -> {
                                ProfileUserModelComponent(
                                    uiModel.mlModel.data,
                                    Modifier.scale(0.95f)
                                )
                                StatsSummaryComponent(
                                    uiModel.averageWellbeing, uiModel.mlModel.data.entriesCount,
                                    uiModel.userStats.data.ratedRiskReasons.maxByOrNull { riskReason -> riskReason.count },
                                    uiModel.userStats.data.symptomsRated.maxByOrNull { symptom -> symptom.count },
                                    modifier = Modifier.scale(0.95f)
                                )
                            }
                        }
                    }
                }

            }
        }
    }
}