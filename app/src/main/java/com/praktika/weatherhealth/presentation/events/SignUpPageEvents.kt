package com.praktika.weatherhealth.presentation.events

sealed class SignUpPageEvents {
    data class OnEmailChange(val email: String) : SignUpPageEvents()
    data class OnPasswordChange(val password: String) : SignUpPageEvents()
    data class OnRepeatPasswordChange(val repeatPassword: String) : SignUpPageEvents()

    object OnChangeShowPassword : SignUpPageEvents()
    object OnNavigateSignIn : SignUpPageEvents()

    object OnGoBack : SignUpPageEvents()
    object OnSignUp : SignUpPageEvents()
    object OnGoogleSignIn : SignUpPageEvents()
}