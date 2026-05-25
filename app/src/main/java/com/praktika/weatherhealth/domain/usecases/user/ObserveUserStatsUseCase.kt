package com.praktika.weatherhealth.domain.usecases.user

import com.praktika.weatherhealth.domain.exceptions.UserUnauthorizedException
import com.praktika.weatherhealth.domain.model.UserStats
import com.praktika.weatherhealth.domain.repository.AuthRepository
import com.praktika.weatherhealth.domain.repository.UserStatsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class ObserveUserStatsUseCase(
    private val authRepository: AuthRepository,
    private val userStatsRepository: UserStatsRepository,
) {
    operator fun invoke(): Flow<Result<UserStats>> {
        val userId = authRepository.authState.value?.uid ?: return MutableStateFlow(
            Result.failure(UserUnauthorizedException())
        )
        return userStatsRepository.observeUserStats(userId)
    }
}