package com.praktika.weatherhealth.domain.repository

import com.praktika.weatherhealth.domain.model.DiaryEntry
import com.praktika.weatherhealth.presentation.model.DiaryDaily
import kotlinx.coroutines.flow.Flow

interface DiaryEntryRepository {
    fun observeDiaryEntries(userId: String): Flow<Result<List<DiaryEntry>>>
}