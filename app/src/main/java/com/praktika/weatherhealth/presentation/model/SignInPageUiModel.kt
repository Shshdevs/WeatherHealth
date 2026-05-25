package com.praktika.weatherhealth.presentation.model

data class SignInPageUiModel(
    val email: String = "",
    val password: String = "",
    val isEmailError: Boolean = false,
    val isPasswordError: Boolean = false,

    val showPassword: Boolean = false,
    val showLoading: Boolean = false,
    val showForgotPasswordDialog: Boolean = false
)