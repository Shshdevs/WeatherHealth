package com.praktika.weatherhealth.domain.usecases.weatherHealth

import com.praktika.weatherhealth.domain.exceptions.UserUnauthorizedException
import com.praktika.weatherhealth.domain.model.DiaryEntry
import com.praktika.weatherhealth.domain.repository.AuthRepository
import com.praktika.weatherhealth.domain.repository.WeatherHealthRepository

class CreateDiaryEntryUseCase(
    private val authRepository: AuthRepository,
    private val weatherHealthRepository: WeatherHealthRepository
) {
    suspend operator fun invoke(diaryEntry: DiaryEntry): Result<Unit> {
        val userId = authRepository.authState.value?.uid ?: return Result.failure(UserUnauthorizedException())
        return weatherHealthRepository.createDiaryEntry(userId, diaryEntry)
    }
}