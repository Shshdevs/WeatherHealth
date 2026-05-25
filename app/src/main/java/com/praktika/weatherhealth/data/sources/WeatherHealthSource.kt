package com.praktika.weatherhealth.data.sources

import com.praktika.weatherhealth.data.dto.DiaryEntryDto
import com.praktika.weatherhealth.data.dto.PredictionDto
import kotlinx.coroutines.flow.Flow

interface WeatherHealthSource {
    val predictions: Flow<Result<List<PredictionDto>>>
    suspend fun loadPredictions(userId: String): Result<Unit>
    suspend fun createDiaryEntry(userId: String, diaryEntry: DiaryEntryDto): Result<Unit>
}