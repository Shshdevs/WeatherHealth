package com.praktika.weatherhealth.domain.repository

import com.praktika.weatherhealth.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun registerUserDeviceToken(userId: String): Result<Unit>
    suspend fun createUser(user: User): Result<Unit>
    fun observeUser(userId: String): Flow<Result<User>>
    suspend fun updateUser(user: User): Result<Unit>
    suspend fun getUserIfExists(userId: String): Result<User?>
}