package com.praktika.weatherhealth.domain.usecases.auth

import com.google.firebase.auth.AuthResult
import com.praktika.weatherhealth.domain.repository.AuthRepository

class SignInUseCase(val authRepository: AuthRepository) {
    suspend operator fun invoke(email: String, password: String): Result<AuthResult> {
        return authRepository.signIn(email, password)
    }
}