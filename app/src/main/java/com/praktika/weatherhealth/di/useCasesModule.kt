package com.praktika.weatherhealth.di

import com.praktika.weatherhealth.domain.usecases.auth.GetAuthStateUseCase
import com.praktika.weatherhealth.domain.usecases.auth.GoogleAuthUseCase
import com.praktika.weatherhealth.domain.usecases.auth.SignInUseCase
import com.praktika.weatherhealth.domain.usecases.auth.SignUpUseCase
import com.praktika.weatherhealth.domain.usecases.datetime.GetCurrentDateTimeInfo
import com.praktika.weatherhealth.domain.usecases.datetime.GetDiaryWeekUseCase
import com.praktika.weatherhealth.domain.usecases.datetime.GetTodayUseCase
import com.praktika.weatherhealth.domain.usecases.diary.ObserveDiaryDailyUseCase
import com.praktika.weatherhealth.domain.usecases.mlModel.GetUserMlModelUseCase
import com.praktika.weatherhealth.domain.usecases.settings.ObserveUserSettingsUseCase
import com.praktika.weatherhealth.domain.usecases.settings.UpdateUserSettingsUseCase
import com.praktika.weatherhealth.domain.usecases.user.CreateUserUseCase
import com.praktika.weatherhealth.domain.usecases.user.GetUserIfExistsUseCase
import com.praktika.weatherhealth.domain.usecases.user.LogOutUseCase
import com.praktika.weatherhealth.domain.usecases.user.ObserveUserStatsUseCase
import com.praktika.weatherhealth.domain.usecases.user.ObserveUserUseCase
import com.praktika.weatherhealth.domain.usecases.user.RegisterUserDeviceTokenUseCase
import com.praktika.weatherhealth.domain.usecases.user.SendPasswordResetLinkUseCase
import com.praktika.weatherhealth.domain.usecases.user.UpdateUserProfileUseCase
import com.praktika.weatherhealth.domain.usecases.weatherHealth.CreateDiaryEntryUseCase
import com.praktika.weatherhealth.domain.usecases.weatherHealth.GetPredictionsUseCase
import com.praktika.weatherhealth.domain.usecases.weatherHealth.LoadPredictionsUseCase
import org.koin.dsl.module

val useCasesModule = module {

    //DATE TIME
    factory { GetTodayUseCase(dateTimeRepository = get()) }
    factory { GetCurrentDateTimeInfo(dateTimeRepository = get()) }
    factory { GetDiaryWeekUseCase(dateTimeRepository = get()) }

    //AUTH
    factory { GetAuthStateUseCase(authRepository = get()) }
    factory { GoogleAuthUseCase(tokenProvider = get(), authRepository = get()) }
    factory { SignInUseCase(authRepository = get()) }
    factory { SignUpUseCase(authRepository = get()) }
    factory { SendPasswordResetLinkUseCase(authRepository = get()) }
    factory { LogOutUseCase(authRepository = get()) }

    //USER
    factory { RegisterUserDeviceTokenUseCase(userRepository = get()) }
    factory { GetUserIfExistsUseCase(get()) }
    factory { CreateUserUseCase(userRepository = get()) }
    factory { ObserveUserUseCase(userRepository = get(), authRepository = get()) }
    factory { UpdateUserProfileUseCase(authRepository = get(), userRepository = get()) }
    factory { ObserveUserStatsUseCase(userStatsRepository = get(), authRepository = get()) }

    //USER ML MODEL
    factory { GetUserMlModelUseCase(authRepository = get(), userMlModelRepository = get()) }
    //USER SETTINGS
    factory { ObserveUserSettingsUseCase(userSettingsRepository = get(), authRepository = get()) }
    factory { UpdateUserSettingsUseCase(userSettingsRepository = get(), authRepository = get()) }

    //DIARY
    factory { ObserveDiaryDailyUseCase(diaryEntryRepository = get(), authRepository = get()) }

    //WEATHER HEALTH API
    factory { GetPredictionsUseCase(weatherHealthRepository = get()) }
    factory { LoadPredictionsUseCase(weatherHealthRepository = get(), authRepository = get()) }
    factory { CreateDiaryEntryUseCase(weatherHealthRepository = get(), authRepository = get()) }
}