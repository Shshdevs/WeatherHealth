package com.praktika.weatherhealth.data.sources

import com.praktika.weatherhealth.data.dto.UserMlModelDto
import kotlinx.coroutines.flow.Flow

interface UserMlModelSource {
    fun getUserMlModel(userId: String): Flow<Result<UserMlModelDto>>
}