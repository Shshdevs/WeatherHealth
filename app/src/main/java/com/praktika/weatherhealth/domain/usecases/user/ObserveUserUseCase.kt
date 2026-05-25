package com.praktika.weatherhealth.domain.usecases.user

import com.praktika.weatherhealth.domain.exceptions.UserUnauthorizedException
import com.praktika.weatherhealth.domain.model.User
import com.praktika.weatherhealth.domain.repository.AuthRepository
import com.praktika.weatherhealth.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class ObserveUserUseCase(
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository
) {
    operator fun invoke(): Flow<Result<User>> {
        val userId = authRepository.authState.value?.uid ?: return MutableStateFlow(Result.failure(UserUnauthorizedException()))
        return userRepository.observeUser(userId)
    }
}