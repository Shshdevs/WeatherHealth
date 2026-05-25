package com.praktika.weatherhealth.domain.usecases.diary

import android.util.Log
import com.praktika.weatherhealth.domain.exceptions.UserUnauthorizedException
import com.praktika.weatherhealth.domain.model.DiaryEntry
import com.praktika.weatherhealth.domain.repository.AuthRepository
import com.praktika.weatherhealth.domain.repository.DiaryEntryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class ObserveDiaryDailyUseCase(
    private val authRepository: AuthRepository,
    private val diaryEntryRepository: DiaryEntryRepository,
) {
    operator fun invoke(): Flow<Result<List<DiaryEntry>>> {
        val userId = authRepository.authState.value?.uid ?: return MutableStateFlow(
            Result.failure(UserUnauthorizedException())
        )
        return diaryEntryRepository.observeDiaryEntries(userId)
    }
}