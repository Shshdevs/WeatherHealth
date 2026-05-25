package com.praktika.weatherhealth.di

import com.praktika.weatherhealth.data.repository.LocationRepositoryImpl
import com.praktika.weatherhealth.domain.repository.LocationRepository
import com.praktika.weatherhealth.platform.location.LocationManager
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val locationModule  = module{
    single<LocationManager>{ LocationManager(androidContext()) }
    single<LocationRepository> {
        LocationRepositoryImpl(
            locationManager = get()
        )
    }
}