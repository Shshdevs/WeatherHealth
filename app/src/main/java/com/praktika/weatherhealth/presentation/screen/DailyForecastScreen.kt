package com.praktika.weatherhealth.presentation.screen

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.praktika.weatherhealth.domain.state.UiState
import com.praktika.weatherhealth.presentation.model.DailyPredictions
import com.praktika.weatherhealth.presentation.ui.content.ForecastPageContent
import com.praktika.weatherhealth.presentation.viewmodels.ForecastGraphViewModel

@RequiresApi(Build.VERSION_CODES.TIRAMISU)
@Composable
fun DailyForecastPage(viewModel: ForecastGraphViewModel) {
    val pageUiModel by viewModel.forecastPageUiModel.collectAsState()

    ForecastPageContent(
        uiModel = pageUiModel,
        viewModel::onForecastPageEvent
    )
}