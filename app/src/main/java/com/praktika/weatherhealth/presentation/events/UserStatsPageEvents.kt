package com.praktika.weatherhealth.presentation.events

sealed class UserStatsPageEvents {
    object OnRetry : UserStatsPageEvents()
    object OnRetryLoadModel : UserStatsPageEvents()

    data class OnChartPeriodSelected(val chartPeriod: Int) : UserStatsPageEvents()
}