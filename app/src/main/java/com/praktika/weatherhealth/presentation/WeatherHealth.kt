package com.praktika.weatherhealth.presentation

import android.Manifest
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.praktika.weatherhealth.presentation.navigation.Destination
import com.praktika.weatherhealth.presentation.navigation.NavHost
import com.praktika.weatherhealth.presentation.navigation.NavItems
import com.praktika.weatherhealth.presentation.navigation.Navigator
import com.praktika.weatherhealth.presentation.ui.theme.gray
import com.praktika.weatherhealth.presentation.ui.theme.purpleMain
import com.praktika.weatherhealth.presentation.ui.theme.white
import com.praktika.weatherhealth.presentation.ui.theme.whiteBackground
import com.praktika.weatherhealth.presentation.ui.theme.whiteTinted
import org.koin.compose.koinInject

@Composable
fun WeatherHealth() {

    var locationPermissionsGranted by remember { mutableStateOf(false) }
    var notificationPermissionGranted by remember { mutableStateOf(false) }

    val permissionLauncher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { permissions ->
            locationPermissionsGranted =
                permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
                        permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
            notificationPermissionGranted =
                permissions[Manifest.permission.POST_NOTIFICATIONS] == true

        }

    LaunchedEffect(Unit) {
        permissionLauncher.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION,
                Manifest.permission.POST_NOTIFICATIONS
            )
        )
    }
    
    val navController = rememberNavController()
    val navItems = listOf(
        NavItems.Forecast,
        NavItems.Diary,
        NavItems.NewDiaryEntry,
        NavItems.Statistics,
        NavItems.Profile
    )

    val navigator = koinInject<Navigator>()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val hideMenuExtras by navigator.hideMenu.collectAsState()
    Log.d("Hide tag", hideMenuExtras.toString())
    val hideMenuRoutes =
        listOf(
            "prediction",
            Destination.NewDiaryEntry.route,
            Destination.Splash.route,
            "auth_graph",
            Destination.AuthGraph.route,
            Destination.OnboardingForm.route
        ).any { hidden ->
            backStackEntry?.destination?.route?.contains(hidden) == true ||
                    backStackEntry?.destination?.hierarchy?.any {
                        it.route == hidden
                    } == true
        }

    Scaffold(
        floatingActionButton = {
            val fab = navItems.first { it.isFab }
            if (!hideMenuRoutes && !hideMenuExtras) {
                FloatingActionButton(
                    onClick = {
                        navController.navigate(fab.route)
                    },
                    containerColor = purpleMain,
                    contentColor = whiteTinted
                ) {
                    Icon(painterResource(fab.icon), contentDescription = null)
                }
            }
        },
        bottomBar = {
            if (!hideMenuRoutes && !hideMenuExtras) {
                BottomAppBar(
                    actions = {
                        navItems.forEach { item ->
                            if (!item.isFab) {
                                NavigationBarItem(
                                    selected = backStackEntry?.destination?.hierarchy?.any { it.route == item.route } == true,
                                    onClick = {
                                        navController.navigate(item.route)
                                    },
                                    icon = {
                                        Icon(
                                            painter = painterResource(item.icon),
                                            contentDescription = null
                                        )
                                    },
                                    label = {
                                        item.labelRes?.let { Text(stringResource(it)) }
                                    },
                                    alwaysShowLabel = true,
                                    colors = NavigationBarItemDefaults.colors(
                                        indicatorColor = whiteTinted,
                                        selectedIconColor = purpleMain,
                                        unselectedIconColor = gray,
                                        selectedTextColor = purpleMain,
                                        unselectedTextColor = gray
                                    )
                                )
                            }
                        }
                    },
                    containerColor = white,
                )
            }
        },
        containerColor = whiteBackground
    ) { paddingValues ->
        NavHost(
            navController, Modifier
                .fillMaxSize()
                .padding(paddingValues),
            navigator = navigator
        )

    }

}

