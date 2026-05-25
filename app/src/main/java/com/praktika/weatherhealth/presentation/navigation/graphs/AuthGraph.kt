package com.praktika.weatherhealth.presentation.navigation.graphs

import androidx.compose.runtime.remember
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.praktika.weatherhealth.presentation.navigation.Destination
import com.praktika.weatherhealth.presentation.screen.AuthMainPage
import com.praktika.weatherhealth.presentation.screen.SignInScreen
import com.praktika.weatherhealth.presentation.screen.SignUpScreen
import com.praktika.weatherhealth.presentation.viewmodels.AuthViewModel
import org.koin.compose.viewmodel.koinViewModel

fun NavGraphBuilder.authGraph(navController: NavHostController) {
    navigation(
        route = Destination.AuthGraph.route,
        startDestination = Destination.Auth.route
    ) {
        composable(Destination.Auth.route) { entry ->
            val parentEntry = remember(entry) {
                navController.getBackStackEntry(Destination.AuthGraph.route)
            }

            val graphViewModel: AuthViewModel = koinViewModel(
                viewModelStoreOwner = parentEntry
            )
            AuthMainPage(graphViewModel)

        }

        composable(Destination.SignIn.route) { entry ->
            val parentEntry = remember(entry) {
                navController.getBackStackEntry(Destination.AuthGraph.route)
            }

            val graphViewModel: AuthViewModel = koinViewModel(
                viewModelStoreOwner = parentEntry
            )
            SignInScreen(graphViewModel)
        }
        composable(Destination.SignUp.route) { entry ->
            val parentEntry = remember(entry) {
                navController.getBackStackEntry(Destination.AuthGraph.route)
            }

            val graphViewModel: AuthViewModel = koinViewModel(
                viewModelStoreOwner = parentEntry
            )
            SignUpScreen(graphViewModel)
        }
    }
}