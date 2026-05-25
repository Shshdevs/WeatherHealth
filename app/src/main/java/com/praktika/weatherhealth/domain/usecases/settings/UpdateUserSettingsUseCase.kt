package com.praktika.weatherhealth.domain.usecases.settings

import com.praktika.weatherhealth.domain.exceptions.UserUnauthorizedException
import com.praktika.weatherhealth.domain.model.UserSettings
import com.praktika.weatherhealth.domain.repository.AuthRepository
import com.praktika.weatherhealth.domain.repository.UserSettingsRepository

class UpdateUserSettingsUseCase(
    private val authRepository: AuthRepository,
    private val userSettingsRepository: UserSettingsRepository
) {
    suspend operator fun invoke(settings: UserSettings): Result<Unit> {
        val userId = authRepository.authState.value?.uid ?: return Result.failure(UserUnauthorizedException())
        return userSettingsRepository.updateUserSettings(userId, settings)
    }
}