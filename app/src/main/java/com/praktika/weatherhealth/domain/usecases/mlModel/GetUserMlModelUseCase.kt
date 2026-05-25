package com.praktika.weatherhealth.domain.usecases.mlModel

import com.praktika.weatherhealth.domain.exceptions.UserUnauthorizedException
import com.praktika.weatherhealth.domain.model.UserMlModel
import com.praktika.weatherhealth.domain.repository.AuthRepository
import com.praktika.weatherhealth.domain.repository.UserMlModelRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class GetUserMlModelUseCase(
    private val authRepository: AuthRepository,
    private val userMlModelRepository: UserMlModelRepository,
) {
    operator fun invoke(): Flow<Result<UserMlModel>> {
        val userId = authRepository.authState.value?.uid ?: return MutableStateFlow(Result.failure(
            UserUnauthorizedException()
        ))
        return userMlModelRepository.getUserMlModel(userId)
    }
}