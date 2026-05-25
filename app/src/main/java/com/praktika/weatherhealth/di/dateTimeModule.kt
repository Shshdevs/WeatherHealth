package com.praktika.weatherhealth.di

import com.praktika.weatherhealth.data.sources.DateProvider
import com.praktika.weatherhealth.data.sources.DateProviderImpl
import org.koin.dsl.module

val dateTimeModule = module {
    single<DateProvider> { DateProviderImpl() }
}