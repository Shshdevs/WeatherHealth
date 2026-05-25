package com.praktika.weatherhealth.domain.usecases.user

import com.praktika.weatherhealth.domain.model.User
import com.praktika.weatherhealth.domain.repository.UserRepository

class CreateUserUseCase(private val userRepository: UserRepository) {
    suspend operator fun invoke(user: User): Result<Unit>{
        return userRepository.createUser(user)
    }
}