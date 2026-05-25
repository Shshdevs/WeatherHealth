package com.praktika.weatherhealth.di

import com.praktika.weatherhealth.presentation.viewmodels.AuthViewModel
import com.praktika.weatherhealth.presentation.viewmodels.CreateDiaryEntryViewModel
import com.praktika.weatherhealth.presentation.viewmodels.DiaryViewModel
import com.praktika.weatherhealth.presentation.viewmodels.ForecastGraphViewModel
import com.praktika.weatherhealth.presentation.viewmodels.OnboardingFormViewModel
import com.praktika.weatherhealth.presentation.viewmodels.UserProfilePageViewModel
import com.praktika.weatherhealth.presentation.viewmodels.UserStatsViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModelsModule = module {

    viewModel<ForecastGraphViewModel> {
        ForecastGraphViewModel(
            navigator = get(),
            loadPredictionsUseCase = get(),
            getPredictionsUseCase = get()
        )
    }

    viewModel {
        AuthViewModel(
            navigator = get(),
            sendPasswordResetLinkUseCase = get(),
            createUserUseCase = get(),
            signInUseCase = get(),
            signUpUseCase = get(),
            googleAuthUseCase = get(),
            getUserIfExistsUseCase = get(),
            registerUserDeviceTokenUseCase = get()
        )
    }

    viewModel<CreateDiaryEntryViewModel> {
        CreateDiaryEntryViewModel(
            navigator = get(),
            getCurrentDateTimeInfo = get(),
            createDiaryEntryUseCase = get()
        )
    }

    viewModel<UserProfilePageViewModel> {
        UserProfilePageViewModel(
            logOutUseCase = get(),
            sendPasswordResetLinkUseCase = get(),
            observeUserUseCase = get(),
            getUserMlModelUseCase = get(),
            observeUserSettings = get(),
            updateUserProfileUseCase = get(),
            updateUserSettingsUseCase = get(),
            navigator = get(),

        )
    }
    viewModel<DiaryViewModel>{DiaryViewModel(
        navigator = get(),
        observeDiaryDailyUseCase = get(),
        getTodayUseCase = get(),
        getDiaryWeekUseCase = get()
    )}

    viewModel <UserStatsViewModel>{
        UserStatsViewModel(
            observeUserStatsUseCase = get(),
            getTodayUseCase = get(),
            getUserModelUseCase = get()
        )
    }

    viewModel <OnboardingFormViewModel>{
        OnboardingFormViewModel(
            navigator = get(),
            updateUserUserUseCase = get()
        )
    }
}