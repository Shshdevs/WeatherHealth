package com.praktika.weatherhealth.domain.repository

import com.praktika.weatherhealth.domain.model.UserMlModel
import kotlinx.coroutines.flow.Flow

interface UserMlModelRepository {
    fun getUserMlModel(userId: String): Flow<Result<UserMlModel>>
}