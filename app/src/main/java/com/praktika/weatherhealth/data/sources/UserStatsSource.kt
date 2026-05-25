package com.praktika.weatherhealth.data.sources

import com.praktika.weatherhealth.data.dto.UserStatsDto
import kotlinx.coroutines.flow.Flow

interface UserStatsSource {
    fun observeUserStats(userId: String): Flow<Result<UserStatsDto>>
}