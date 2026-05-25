package com.praktika.weatherhealth.domain.usecases.user

import com.praktika.weatherhealth.domain.repository.AuthRepository

class SendPasswordResetLinkUseCase(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(email: String): Result<Unit> {
        return authRepository.sendPasswordResetLink(email)
    }
}