package com.praktika.weatherhealth.domain.usecases.user

import com.praktika.weatherhealth.domain.exceptions.UserUnauthorizedException
import com.praktika.weatherhealth.domain.repository.AuthRepository
import com.praktika.weatherhealth.domain.repository.UserRepository

class RegisterUserDeviceTokenUseCase(
    private val userRepository: UserRepository,
) {
    suspend operator fun invoke(userId: String): Result<Unit> {
        return userRepository.registerUserDeviceToken(userId)
    }
}