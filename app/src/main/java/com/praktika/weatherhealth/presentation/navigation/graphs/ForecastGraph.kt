package com.praktika.weatherhealth.presentation.navigation.graphs

import androidx.compose.runtime.remember
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.praktika.weatherhealth.presentation.navigation.Destination
import com.praktika.weatherhealth.presentation.screen.DailyForecastPage
import com.praktika.weatherhealth.presentation.screen.PredictionPageScreen
import com.praktika.weatherhealth.presentation.viewmodels.ForecastGraphViewModel
import org.koin.compose.viewmodel.koinViewModel

fun NavGraphBuilder.forecastGraph(
    navController: NavController,
) {
    navigation(
        route = Destination.ForecastGraph.route,
        startDestination = Destination.Forecast.route
    ) {
        composable(Destination.Forecast.route) { entry ->
            val parentEntry = remember(entry) {
                navController.getBackStackEntry(Destination.RootGraph.route)
            }

            val graphViewModel: ForecastGraphViewModel = koinViewModel(
                viewModelStoreOwner = parentEntry
            )
            DailyForecastPage(graphViewModel)
        }

        composable(Destination.PredictionPage.route) { entry ->
            val parentEntry = remember(entry) {
                navController.getBackStackEntry(Destination.RootGraph.route)
            }

            val graphViewModel: ForecastGraphViewModel = koinViewModel(
                viewModelStoreOwner = parentEntry
            )
            PredictionPageScreen(graphViewModel)
        }
    }
}