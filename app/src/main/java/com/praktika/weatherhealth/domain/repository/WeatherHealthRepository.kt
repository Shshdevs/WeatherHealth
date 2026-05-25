package com.praktika.weatherhealth.domain.repository

import com.praktika.weatherhealth.domain.model.DiaryEntry
import com.praktika.weatherhealth.domain.model.Prediction
import kotlinx.coroutines.flow.Flow

interface WeatherHealthRepository {
    val predictions: Flow<Result<List<Prediction>>>
    suspend fun loadPredictions(userId: String): Result<Unit>
    suspend fun createDiaryEntry(userId: String, diaryEntry: DiaryEntry): Result<Unit>
}