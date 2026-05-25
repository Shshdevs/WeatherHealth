package com.praktika.weatherhealth.domain.usecases.settings

import com.praktika.weatherhealth.domain.exceptions.UserUnauthorizedException
import com.praktika.weatherhealth.domain.model.UserSettings
import com.praktika.weatherhealth.domain.repository.AuthRepository
import com.praktika.weatherhealth.domain.repository.UserSettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class ObserveUserSettingsUseCase(
    private val authRepository: AuthRepository,
    private val userSettingsRepository: UserSettingsRepository
) {
    operator fun invoke(): Flow<Result<UserSettings>> {
        val userId = authRepository.authState.value?.uid ?: return MutableStateFlow(Result.failure(UserUnauthorizedException()))
        return userSettingsRepository.observeUserSettings(userId)
    }
}