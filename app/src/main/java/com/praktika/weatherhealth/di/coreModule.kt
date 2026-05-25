package com.praktika.weatherhealth.di

import android.location.Geocoder
import com.google.firebase.FirebaseApp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.messaging.FirebaseMessaging
import com.praktika.weatherhealth.presentation.navigation.Navigator
import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import java.util.Locale

val coreModule = module {

    single<Geocoder> { Geocoder(androidContext(), Locale.getDefault()) }
    single<HttpClient> {
        HttpClient {
            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                }
                )
            }
            install(HttpTimeout) {
                requestTimeoutMillis = 30000
                connectTimeoutMillis = 30000
                socketTimeoutMillis = 30000
            }

            install(Logging) {
                logger = Logger.DEFAULT
                level = LogLevel.ALL
            }
        }
    }

    single<Navigator> { Navigator() }
    single<FirebaseFirestore> {
        FirebaseFirestore.getInstance(
            FirebaseApp.getInstance(),
            "default"
        )
    }
    single<FirebaseAuth> { FirebaseAuth.getInstance() }
    single<FirebaseMessaging> { FirebaseMessaging.getInstance() }

}