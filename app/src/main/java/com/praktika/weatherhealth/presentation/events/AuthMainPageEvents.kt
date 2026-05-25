package com.praktika.weatherhealth.presentation.events

sealed class AuthMainPageEvents {
    object NavigateSignIn : AuthMainPageEvents()
    object NavigateSignUp : AuthMainPageEvents()
    object GoogleSignIn : AuthMainPageEvents()
}