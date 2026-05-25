package com.praktika.weatherhealth.presentation.navigation

import com.praktika.weatherhealth.domain.model.Prediction

sealed class Destination(val route: String) {
    data object Splash : Destination("splash")

    object Forecast : Destination("forecast")
    object Diary : Destination("diary")
    object Profile : Destination("profile")
    object NewDiaryEntry : Destination("add_diary_entry")
    object Statistics : Destination("stats")

    object RootGraph : Destination("root")
    data object DiaryEntry : Destination(Diary.route + "/entry/{entryId}") {
        fun create(entryId: String) = Diary.route + "/entry/$entryId"
    }

    data object PredictionPage : Destination(
        Forecast.route + "/prediction/{predictionKey}"
    ) {
        fun create(prediction: Prediction): String {
            val key =
                "${prediction.forecastDate}_${prediction.period.fromHour}_${prediction.period.toHour}"
            return Forecast.route + "/prediction/$key"
        }
    }

    object ForecastGraph : Destination("forecast_graph")
    object DiaryGraph : Destination("diary_graph")
    object ProfileGraph : Destination("profile_graph")
    object StatisticsGraph : Destination("stats_graph")

    object Auth : Destination("auth")
    object SignIn : Destination("sign_in")
    object SignUp : Destination("sign_up")
    object AuthGraph : Destination("auth_graph")
    object OnboardingForm: Destination("onboarding_form")
}