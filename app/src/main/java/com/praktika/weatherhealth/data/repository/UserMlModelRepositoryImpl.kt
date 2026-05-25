package com.praktika.weatherhealth.data.repository

import com.praktika.weatherhealth.data.mappers.toDomain
import com.praktika.weatherhealth.data.sources.UserMlModelSource
import com.praktika.weatherhealth.domain.model.UserMlModel
import com.praktika.weatherhealth.domain.repository.UserMlModelRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserMlModelRepositoryImpl(private val source: UserMlModelSource) : UserMlModelRepository {
    override fun getUserMlModel(userId: String): Flow<Result<UserMlModel>> {
        return source.getUserMlModel(userId).map { result -> result .map { it.toDomain() }}
    }
}