package com.praktika.weatherhealth.presentation.navigation

import androidx.navigation.NavHostController
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class Navigator {

    private val _hideMenu = MutableStateFlow(false)
    val hideMenu = _hideMenu.asStateFlow()
    lateinit var navController: NavHostController

    fun navigate(
        route: String,
        popUpTo: String? = null,
        inclusive: Boolean = false,
    ) {
        navController.navigate(route) {
            popUpTo?.let {
                popUpTo(it) {
                    this.inclusive = inclusive
                }
            }

            launchSingleTop = false
        }
    }

    fun changeMenuVisibility(visible: Boolean) {
        _hideMenu.update { !visible }
    }

    fun navigateLogOut() {
        navController.navigate(Destination.AuthGraph.route) {
            popUpTo(0) {
                inclusive = true
            }
        }
    }

    fun navigate(route: String) {
        navController.navigate(route) {
            launchSingleTop = true
        }
    }

    fun back() {
        navController.popBackStack()
    }
}