package com.praktika.weatherhealth.presentation.ui.content

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.state.UiState
import com.praktika.weatherhealth.presentation.events.ForecastPageEvents
import com.praktika.weatherhealth.presentation.model.DailyPredictions
import com.praktika.weatherhealth.presentation.model.DailyPredictions.Companion.day
import com.praktika.weatherhealth.presentation.model.DailyPredictions.Companion.monthStringRes
import com.praktika.weatherhealth.presentation.model.DailyPredictions.Companion.weekDayRes
import com.praktika.weatherhealth.presentation.model.DailyPredictions.Companion.year
import com.praktika.weatherhealth.presentation.model.ForecastPageUiModel
import com.praktika.weatherhealth.presentation.ui.cards.PredictionCardItem
import com.praktika.weatherhealth.presentation.ui.components.ErrorCardComponent
import com.praktika.weatherhealth.presentation.ui.components.LoadingComponent
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteBackground
import com.praktika.weatherhealth.presentation.ui.widgets.DatePill

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForecastPageContent(
    uiModel: ForecastPageUiModel,
    onEvent: (ForecastPageEvents) -> Unit,
) {
    Column {
        TopAppBar(
            title = {
                Column(
                    Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        stringResource(R.string.forecast_for_day),
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp
                    )
                    Text(
                        stringResource(R.string.app_name),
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
        when (uiModel.predictionsUiState) {
            is UiState.Error -> {
                Box(Modifier.fillMaxSize()) {
                    ErrorCardComponent(
                        { onEvent(ForecastPageEvents.OnReload) },
                        Modifier.align(Alignment.Center)
                    )
                }
            }

            UiState.Loading -> {
                Box(Modifier.fillMaxSize()) {
                    LoadingComponent(Modifier.align(Alignment.Center))
                }
            }

            is UiState.Success<List<DailyPredictions>> -> {
                DatePill(
                    uiModel.predictionsUiState.data[uiModel.currentPredictionIndex].let {
                        "${it.day} ${stringResource(it.monthStringRes)} ${it.year}, ${
                            stringResource(
                                it.weekDayRes
                            )
                        }"
                    },
                    { onEvent(ForecastPageEvents.OnPreviousPrediction) },
                    { onEvent(ForecastPageEvents.OnNextPrediction) }
                )
                LazyColumn(Modifier.fillMaxSize()) {
                    items(uiModel.predictionsUiState.data[uiModel.currentPredictionIndex].predictions) { prediction ->
                        PredictionCardItem(prediction) {
                            onEvent(ForecastPageEvents.OnNavigatePrediction(prediction))
                        }
                    }
                }
            }
        }

    }

}