package com.praktika.weatherhealth.presentation.navigation

import com.praktika.weatherhealth.R

sealed class NavItems(
    val route: String,
    val icon: Int,
    val labelRes: Int? = null,
    val isFab: Boolean = false
) {
    object Forecast : NavItems(Destination.ForecastGraph.route, R.drawable.weather, R.string.predictions)
    object Diary : NavItems(Destination.DiaryGraph.route, R.drawable.diary, R.string.diary)
    object Profile : NavItems(Destination.ProfileGraph.route, R.drawable.profile, R.string.profile)
    object Statistics : NavItems(Destination.Statistics.route, R.drawable.stats, R.string.stats)
    object NewDiaryEntry : NavItems(Destination.NewDiaryEntry.route, R.drawable.add_note, null, true)
}