package com.praktika.weatherhealth.data.repository

import com.praktika.weatherhealth.data.mappers.toDomain
import com.praktika.weatherhealth.data.mappers.toDto
import com.praktika.weatherhealth.data.sources.UserSettingsSource
import com.praktika.weatherhealth.domain.model.UserSettings
import com.praktika.weatherhealth.domain.repository.UserSettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserSettingsRepositoryImpl(
    private val source: UserSettingsSource
): UserSettingsRepository {
    override fun observeUserSettings(userId: String): Flow<Result<UserSettings>> {
       return source.observeUserSettings(userId).map { result -> result.map { settings -> settings.toDomain() } }
    }

    override suspend fun updateUserSettings(userId: String, userSettings: UserSettings): Result<Unit> {
        return source.updateUserSettings(userId, userSettings.toDto())
    }
}