package com.praktika.weatherhealth.presentation.events

sealed class ProfilePageEvents {
    object OnResetPassword: ProfilePageEvents()
    object OnLogOut: ProfilePageEvents()
    object OnRetry : ProfilePageEvents()
    object OnChangeOpenNotificationsSettings : ProfilePageEvents()
    object OnChangeOpenResetPassword : ProfilePageEvents()
    object OnChangeOpenLogOut : ProfilePageEvents()
    object OnChangeOpenSettings : ProfilePageEvents()
    object OnChangeOpenEditInfo : ProfilePageEvents()
}

