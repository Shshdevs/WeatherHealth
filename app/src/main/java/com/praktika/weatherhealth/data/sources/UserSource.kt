package com.praktika.weatherhealth.data.sources

import com.praktika.weatherhealth.data.dto.UserDto
import kotlinx.coroutines.flow.Flow

interface UserSource {
    suspend fun registerUserDeviceToken(userId: String): Result<Unit>
    suspend fun createUser(user: UserDto): Result<Unit>
    fun observeUser(userId: String): Flow<Result<UserDto>>
    suspend fun updateUser(user: UserDto): Result<Unit>
    suspend fun getUserIfExists(userId: String): Result<UserDto?>
}