package com.praktika.weatherhealth.di

import com.praktika.weatherhealth.data.sources.AuthSource
import com.praktika.weatherhealth.data.sources.AuthSourceImpl
import com.praktika.weatherhealth.data.sources.DiaryEntrySource
import com.praktika.weatherhealth.data.sources.DiaryEntrySourceImpl
import com.praktika.weatherhealth.data.sources.UserMlModelSource
import com.praktika.weatherhealth.data.sources.UserMlModelSourceImpl
import com.praktika.weatherhealth.data.sources.UserSettingsSource
import com.praktika.weatherhealth.data.sources.UserSettingsSourceImpl
import com.praktika.weatherhealth.data.sources.UserSource
import com.praktika.weatherhealth.data.sources.UserSourceImpl
import com.praktika.weatherhealth.data.sources.UserStatsSource
import com.praktika.weatherhealth.data.sources.UserStatsSourceImpl
import com.praktika.weatherhealth.data.sources.WeatherHealthSource
import com.praktika.weatherhealth.data.sources.WeatherHealthSourceImpl
import org.koin.dsl.module

val sourcesModule = module {
    single<AuthSource> { AuthSourceImpl(firebaseAuth = get()) }
    single<UserSource> { UserSourceImpl(firestore = get(), fcm = get(), locationManager = get()) }
    single<UserStatsSource> { UserStatsSourceImpl(firestore = get()) }
    single<UserSettingsSource> { UserSettingsSourceImpl(firestore = get()) }
    single<UserMlModelSource> { UserMlModelSourceImpl(firestore = get()) }
    single<DiaryEntrySource> { DiaryEntrySourceImpl(firestore = get()) }
    single<WeatherHealthSource> {
        WeatherHealthSourceImpl(
            httpClient = get(),
            locationManager = get(),
            datetimeProvider = get()
        )
    }
}