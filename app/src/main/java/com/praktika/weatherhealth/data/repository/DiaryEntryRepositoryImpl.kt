package com.praktika.weatherhealth.data.repository

import android.util.Log
import com.praktika.weatherhealth.data.mappers.toDomain
import com.praktika.weatherhealth.data.sources.DiaryEntrySource
import com.praktika.weatherhealth.domain.model.DiaryEntry
import com.praktika.weatherhealth.domain.repository.DiaryEntryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DiaryEntryRepositoryImpl(
    private val source: DiaryEntrySource,
) : DiaryEntryRepository {
    override fun observeDiaryEntries(userId: String): Flow<Result<List<DiaryEntry>>> {
        return source.observeDiaryEntries(userId).map { result ->
            result.map {
                it.map { entry ->
                    entry.toDomain()
                }
            }
        }
    }
}