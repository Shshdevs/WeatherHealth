package com.praktika.weatherhealth.presentation.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.praktika.weatherhealth.presentation.navigation.graphs.authGraph
import com.praktika.weatherhealth.presentation.navigation.graphs.diaryGraph
import com.praktika.weatherhealth.presentation.navigation.graphs.forecastGraph
import com.praktika.weatherhealth.presentation.navigation.graphs.profileGraph
import com.praktika.weatherhealth.presentation.navigation.graphs.statsGraph
import com.praktika.weatherhealth.presentation.screen.CreateDiaryEntryScreen
import com.praktika.weatherhealth.presentation.screen.OnboardingFormScreen
import com.praktika.weatherhealth.presentation.screen.SplashRoute
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun NavHost(
    navController: NavHostController,
    modifier: Modifier,
    navigator: Navigator,
) {
    navigator.navController = navController

    NavHost(
        navController = navController,
        startDestination = Destination.RootGraph.route,
        modifier = modifier,
        enterTransition = {
            slideInHorizontally(
                initialOffsetX = { it },
                animationSpec = tween(300)
            )
        },
        exitTransition = {
            slideOutHorizontally(
                targetOffsetX = { -it },
                animationSpec = tween(300)
            )
        },
        popEnterTransition = {
            slideInHorizontally(
                initialOffsetX = { -it },
                animationSpec = tween(300)
            )
        },
        popExitTransition = {
            slideOutHorizontally(
                targetOffsetX = { it },
                animationSpec = tween(300)
            )
        }
    ) {
        navigation(
            route = Destination.RootGraph.route,
            startDestination = Destination.Splash.route,
        ) {
            composable(Destination.Splash.route) {
                SplashRoute(
                    onAuthorized = {
                        navController.navigate(Destination.ForecastGraph.route) {
                            popUpTo(Destination.Splash.route) { inclusive = true }
                        }
                    },
                    onUnauthorized = {
                        navController.navigate(Destination.AuthGraph.route) {
                            popUpTo(Destination.Splash.route) { inclusive = true }
                        }
                    },
                    onFillForm = {
                        navController.navigate(Destination.OnboardingForm.route) {
                            popUpTo(Destination.Splash.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Destination.OnboardingForm.route) { OnboardingFormScreen(koinViewModel()) }
            composable(Destination.NewDiaryEntry.route) { CreateDiaryEntryScreen(koinViewModel()) }
            authGraph(navController)
            forecastGraph(navController)
            profileGraph(navController)
            statsGraph(navController)
            diaryGraph(navController)
        }
    }
}