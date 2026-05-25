package com.praktika.weatherhealth.data.repository

import com.praktika.weatherhealth.data.mappers.toDomain
import com.praktika.weatherhealth.data.mappers.toDto
import com.praktika.weatherhealth.data.sources.WeatherHealthSource
import com.praktika.weatherhealth.domain.model.DiaryEntry
import com.praktika.weatherhealth.domain.model.Prediction
import com.praktika.weatherhealth.domain.repository.WeatherHealthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class WeatherHealthRepositoryImpl(
    private val source: WeatherHealthSource,
) : WeatherHealthRepository {
    override val predictions: Flow<Result<List<Prediction>>> =
        source.predictions.map { result ->
            result.map { list ->
                list.map { it.toDomain() }
            }
        }

    override suspend fun loadPredictions(userId: String): Result<Unit> {
        return source.loadPredictions(userId)
    }

    override suspend fun createDiaryEntry(
        userId: String,
        diaryEntry: DiaryEntry
    ): Result<Unit> {
        return source.createDiaryEntry(userId, diaryEntry.toDto())
    }

}