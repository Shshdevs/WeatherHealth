package com.praktika.weatherhealth.domain.repository

interface GoogleTokenProvider {
    suspend fun getIdToken(): Result<String>
}