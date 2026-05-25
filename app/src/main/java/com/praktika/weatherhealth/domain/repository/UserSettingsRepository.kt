package com.praktika.weatherhealth.domain.repository

import com.praktika.weatherhealth.domain.model.UserSettings
import kotlinx.coroutines.flow.Flow

interface UserSettingsRepository {
    fun observeUserSettings(userId: String): Flow<Result<UserSettings>>
    suspend fun updateUserSettings(userId: String, userSettings: UserSettings): Result<Unit>
}