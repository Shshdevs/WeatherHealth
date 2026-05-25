package com.praktika.weatherhealth.presentation.screen

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.praktika.weatherhealth.domain.usecases.auth.GetAuthStateUseCase
import com.praktika.weatherhealth.domain.usecases.user.GetUserIfExistsUseCase
import org.koin.compose.koinInject

@SuppressLint("LocalContextResourcesRead")
@Composable
fun SplashRoute(
    getUserIfExistsUseCase: GetUserIfExistsUseCase = koinInject(),
    getAuthStateUseCase: GetAuthStateUseCase = koinInject(),
    onAuthorized: () -> Unit,
    onUnauthorized: () -> Unit,
    onFillForm: () -> Unit,
) {
    val authState by getAuthStateUseCase().collectAsState(initial = null)

    LaunchedEffect(authState) {
        if (authState != null) {
            getUserIfExistsUseCase(authState!!.uid).onSuccess { user ->
                if (user != null) {
                    if (user.profileFilled) onAuthorized()
                    else onFillForm()
                }
            }
        } else {
            onUnauthorized()
        }
    }
}