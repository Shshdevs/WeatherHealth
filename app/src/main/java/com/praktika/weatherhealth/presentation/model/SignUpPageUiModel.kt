package com.praktika.weatherhealth.presentation.model

data class SignUpPageUiModel(
    val email: String = "",
    val password: String = "",
    val repeatPassword: String = "",

    val isEmailError: Boolean = false,
    val isEmailCollision: Boolean = false,
    val isPasswordError: Boolean = false,
    val isPasswordLengthError: Boolean = false,
    val isRepeatPasswordError: Boolean = false,

    val showPassword: Boolean = false,
    val showLoading: Boolean = false,
)