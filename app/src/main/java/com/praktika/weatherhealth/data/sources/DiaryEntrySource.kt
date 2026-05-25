package com.praktika.weatherhealth.data.sources

import com.praktika.weatherhealth.data.dto.DiaryEntryDto
import kotlinx.coroutines.flow.Flow

interface DiaryEntrySource {
    fun observeDiaryEntries(userId: String): Flow<Result<List<DiaryEntryDto>>>
}