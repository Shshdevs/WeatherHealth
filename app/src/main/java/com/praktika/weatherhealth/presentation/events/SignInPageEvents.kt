package com.praktika.weatherhealth.presentation.events

sealed class SignInPageEvents {
    data class OnEmailChange(val email: String) : SignInPageEvents()
    data class OnPasswordChange(val password: String) : SignInPageEvents()
    object OnChangeShowPassword : SignInPageEvents()
    object OnNavigateSignUp : SignInPageEvents()

    object OnChangeForgotPassword : SignInPageEvents()
    object OnSendPasswordResetLink: SignInPageEvents()

    object OnGoBack: SignInPageEvents()
    object OnSignIn: SignInPageEvents()
    object OnGoogleSignIn: SignInPageEvents()
}

