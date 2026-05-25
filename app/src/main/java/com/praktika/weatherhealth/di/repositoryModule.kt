package com.praktika.weatherhealth.di

import com.praktika.weatherhealth.data.mappers.UserMapper
import com.praktika.weatherhealth.data.repository.AuthRepositoryImpl
import com.praktika.weatherhealth.data.repository.DiaryDateTimeRepositoryImpl
import com.praktika.weatherhealth.data.repository.DiaryEntryRepositoryImpl
import com.praktika.weatherhealth.data.repository.GoogleTokenProviderImpl
import com.praktika.weatherhealth.data.repository.UserMlModelRepositoryImpl
import com.praktika.weatherhealth.data.repository.UserRepositoryImpl
import com.praktika.weatherhealth.data.repository.UserSettingsRepositoryImpl
import com.praktika.weatherhealth.data.repository.UserStatsRepositoryImpl
import com.praktika.weatherhealth.data.repository.WeatherHealthRepositoryImpl
import com.praktika.weatherhealth.domain.repository.AuthRepository
import com.praktika.weatherhealth.domain.repository.DateTimeRepository
import com.praktika.weatherhealth.domain.repository.DiaryEntryRepository
import com.praktika.weatherhealth.domain.repository.GoogleTokenProvider
import com.praktika.weatherhealth.domain.repository.UserMlModelRepository
import com.praktika.weatherhealth.domain.repository.UserRepository
import com.praktika.weatherhealth.domain.repository.UserSettingsRepository
import com.praktika.weatherhealth.domain.repository.UserStatsRepository
import com.praktika.weatherhealth.domain.repository.WeatherHealthRepository
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val repositoryModule = module {
    single<DateTimeRepository> { DiaryDateTimeRepositoryImpl(get()) }
    single<GoogleTokenProvider> { GoogleTokenProviderImpl(androidContext()) }

    single<AuthRepository> { AuthRepositoryImpl(source = get()) }
    single<UserRepository> {
        UserRepositoryImpl(
            source = get(),
            userMapper = UserMapper(geoCoder = get())
        )
    }

    single<UserStatsRepository>{ UserStatsRepositoryImpl(source = get())}
    single<UserSettingsRepository> { UserSettingsRepositoryImpl(source = get()) }
    single<UserMlModelRepository> { UserMlModelRepositoryImpl(source = get()) }
    single<DiaryEntryRepository> { DiaryEntryRepositoryImpl(source = get()) }
    single<WeatherHealthRepository> { WeatherHealthRepositoryImpl(source = get()) }
}