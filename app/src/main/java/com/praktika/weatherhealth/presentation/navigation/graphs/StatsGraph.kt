package com.praktika.weatherhealth.presentation.navigation.graphs

import androidx.compose.runtime.remember
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.praktika.weatherhealth.presentation.navigation.Destination
import com.praktika.weatherhealth.presentation.screen.StatsScreen
import com.praktika.weatherhealth.presentation.viewmodels.UserStatsViewModel
import org.koin.compose.viewmodel.koinViewModel

fun NavGraphBuilder.statsGraph(navController: NavController) {
    navigation(
        route = Destination.StatisticsGraph.route,
        startDestination = Destination.Statistics.route
    ) {
        composable(Destination.Statistics.route) { backStackEntry ->

            val parentEntry = remember(backStackEntry) {
                navController.getBackStackEntry(Destination.RootGraph.route)
            }
            val viewModel: UserStatsViewModel = koinViewModel(viewModelStoreOwner = parentEntry)
            StatsScreen(viewModel)
        }
    }
}