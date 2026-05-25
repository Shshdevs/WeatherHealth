package com.praktika.weatherhealth.domain.usecases.auth

import com.google.firebase.auth.AuthResult
import com.praktika.weatherhealth.domain.repository.AuthRepository
import com.praktika.weatherhealth.domain.repository.GoogleTokenProvider

class GoogleAuthUseCase(
    private val tokenProvider: GoogleTokenProvider,
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(): Result<AuthResult> {
        val token = tokenProvider.getIdToken().getOrElse {
            return Result.failure(it)
        }
        return authRepository.googleAuth(token)
    }
}