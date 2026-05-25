package com.praktika.weatherhealth.presentation.navigation.graphs

import androidx.compose.runtime.remember
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.praktika.weatherhealth.presentation.navigation.Destination
import com.praktika.weatherhealth.presentation.screen.DiaryScreen
import com.praktika.weatherhealth.presentation.viewmodels.DiaryViewModel
import org.koin.compose.viewmodel.koinViewModel

fun NavGraphBuilder.diaryGraph(navController: NavController) {
    navigation(
        route = Destination.DiaryGraph.route,
        startDestination = Destination.Diary.route,
    ) {
        composable(Destination.Diary.route) { entry ->
            val parentEntry = remember(entry) {
                navController.getBackStackEntry(Destination.RootGraph.route)
            }
            val viewModel: DiaryViewModel = koinViewModel(viewModelStoreOwner = parentEntry)
            DiaryScreen(viewModel)
        }

        composable(
            route = Destination.DiaryEntry.route,
            arguments = listOf(navArgument("entryId") { type = NavType.StringType })
        ) { entry ->
            val parentEntry = remember(entry) {
                navController.getBackStackEntry(Destination.RootGraph.route)
            }

        }
    }
}