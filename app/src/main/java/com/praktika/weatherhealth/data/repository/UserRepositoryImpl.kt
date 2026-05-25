package com.praktika.weatherhealth.data.repository

import com.praktika.weatherhealth.data.mappers.UserMapper
import com.praktika.weatherhealth.data.sources.UserSource
import com.praktika.weatherhealth.domain.model.User
import com.praktika.weatherhealth.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserRepositoryImpl(
    private val source: UserSource,
    private val userMapper: UserMapper,
) : UserRepository {
    override suspend fun registerUserDeviceToken(userId: String): Result<Unit> {
        return source.registerUserDeviceToken(userId)
    }

    override suspend fun createUser(user: User): Result<Unit> {
        return source.createUser(userMapper.toDto(user))
    }

    override fun observeUser(userId: String): Flow<Result<User>> {
        return source.observeUser(userId)
            .map { result -> result.map { userDto -> userMapper.toDomain(userDto) } }
    }

    override suspend fun updateUser(user: User): Result<Unit> {
        return source.updateUser(userMapper.toDto(user))
    }

    override suspend fun getUserIfExists(userId: String): Result<User?> {
        return source.getUserIfExists(userId)
            .map { userDto -> userDto?.let { userMapper.toDomain(it) } }
    }
}