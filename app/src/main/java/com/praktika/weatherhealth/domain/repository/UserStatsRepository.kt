package com.praktika.weatherhealth.domain.repository

import com.praktika.weatherhealth.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface UserStatsRepository {
    fun observeUserStats(userId: String): Flow<Result<UserStats>>
}