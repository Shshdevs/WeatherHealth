package com.praktika.weatherhealth.di

import org.koin.dsl.module

val appModule = module {
    includes(
        coreModule,
        dateTimeModule,
        locationModule,
        sourcesModule,
        repositoryModule,
        useCasesModule,
        viewModelsModule
    )
}