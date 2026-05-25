package com.praktika.weatherhealth.presentation.navigation.graphs

import androidx.compose.runtime.remember
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.praktika.weatherhealth.presentation.navigation.Destination
import com.praktika.weatherhealth.presentation.screen.ProfileScreen
import com.praktika.weatherhealth.presentation.viewmodels.UserProfilePageViewModel
import org.koin.compose.viewmodel.koinViewModel

fun NavGraphBuilder.profileGraph(navController: NavController) {
    navigation(
        route = Destination.ProfileGraph.route,
        startDestination = Destination.Profile.route
    ) {
        composable(Destination.Profile.route) { entry ->
            val parentEntry =
                remember(entry) { navController.getBackStackEntry(Destination.RootGraph.route) }
            val viewModel: UserProfilePageViewModel =
                koinViewModel(viewModelStoreOwner = parentEntry)
            ProfileScreen(viewModel)
        }
    }
}