package com.praktika.weatherhealth.domain.usecases.user

import com.praktika.weatherhealth.domain.model.User
import com.praktika.weatherhealth.domain.repository.UserRepository

class GetUserIfExistsUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke(userId: String): Result<User?> {
        return userRepository.getUserIfExists(userId)
    }
}