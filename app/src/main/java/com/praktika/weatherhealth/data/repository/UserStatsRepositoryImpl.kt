package com.praktika.weatherhealth.data.repository

import com.praktika.weatherhealth.data.mappers.toDomain
import com.praktika.weatherhealth.data.sources.UserStatsSource
import com.praktika.weatherhealth.domain.model.UserStats
import com.praktika.weatherhealth.domain.repository.UserStatsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserStatsRepositoryImpl(private val source: UserStatsSource) : UserStatsRepository {
    override fun observeUserStats(userId: String): Flow<Result<UserStats>> {
        return source.observeUserStats(userId)
            .map { result -> result.map { userStats -> userStats.toDomain() } }
    }
}