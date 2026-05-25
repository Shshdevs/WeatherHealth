package com.praktika.weatherhealth.data.sources

import com.praktika.weatherhealth.data.dto.UserSettingsDto
import kotlinx.coroutines.flow.Flow

interface UserSettingsSource {
    fun observeUserSettings(userId: String): Flow<Result<UserSettingsDto>>
    suspend fun updateUserSettings(userId: String, userSettings: UserSettingsDto): Result<Unit>
}