package com.praktika.weatherhealth.presentation.ui.content

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.model.Prediction
import com.praktika.weatherhealth.domain.model.Prediction.Companion.day
import com.praktika.weatherhealth.domain.model.Prediction.Companion.monthRes
import com.praktika.weatherhealth.domain.model.Prediction.Companion.weekDayRes
import com.praktika.weatherhealth.domain.model.Prediction.Companion.year
import com.praktika.weatherhealth.presentation.events.PredictionPageEvents
import com.praktika.weatherhealth.presentation.ui.components.NoSymptomsPredictedComponent
import com.praktika.weatherhealth.presentation.ui.components.PossibleSymptomsComponent
import com.praktika.weatherhealth.presentation.ui.components.RecommendationComponent
import com.praktika.weatherhealth.presentation.ui.components.RiskReasonsComponent
import com.praktika.weatherhealth.presentation.ui.components.WeatherConditionGrid
import com.praktika.weatherhealth.presentation.ui.components.PredictionHeader
import com.praktika.weatherhealth.presentation.ui.theme.secondaryTextColor
import com.praktika.weatherhealth.presentation.ui.theme.titleTextColor
import com.praktika.weatherhealth.presentation.ui.theme.whiteBackground
import com.praktika.weatherhealth.presentation.ui.theme.whiteCardColor
import com.praktika.weatherhealth.presentation.ui.widgets.HealthCareDisclaimer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PredictionPageContent(prediction: Prediction, onEvent: (PredictionPageEvents) -> Unit) {
    var expandWeatherCondition by remember { mutableStateOf(false) }
    Column(Modifier.background(whiteBackground)) {
        TopAppBar(
            title = {
                Column(
                    Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        stringResource(R.string.prediction_details),
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp
                    )
                    Text(
                        "${prediction.day} ${stringResource(prediction.monthRes)} ${prediction.year}, ${stringResource(prediction.weekDayRes)}",
                        color = secondaryTextColor,
                        fontSize = 14.sp
                    )
                }
            },
            navigationIcon = {
                IconButton(onClick = { onEvent(PredictionPageEvents.OnGoBack) }) {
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
        LazyColumn(
            contentPadding = PaddingValues(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                ElevatedCard(colors = CardDefaults.cardColors(whiteCardColor)) {
                    Box(Modifier.padding(5.dp)) {
                        PredictionHeader(prediction)
                    }
                }
            }

            item {
                WeatherConditionGrid(
                    prediction.weather,
                    expandWeatherCondition
                ) { expandWeatherCondition = !expandWeatherCondition }
            }

            if (prediction.predictedSymptoms.isNotEmpty()) {
                item {
                    PossibleSymptomsComponent(prediction.predictedSymptoms)
                }
                item {
                    RiskReasonsComponent(prediction.riskReasons)
                }

                item {
                    RecommendationComponent(prediction.recommendations)
                }
            } else {
                item { NoSymptomsPredictedComponent() }
            }
            item {
                HealthCareDisclaimer()
            }
        }
    }
}