package com.praktika.weatherhealth.domain.usecases.user

import com.praktika.weatherhealth.domain.repository.AuthRepository

class LogOutUseCase(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(): Result<Unit> {
        return authRepository.logout()
    }
}