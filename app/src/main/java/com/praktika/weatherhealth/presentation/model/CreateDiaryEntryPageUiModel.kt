package com.praktika.weatherhealth.presentation.model

import com.praktika.weatherhealth.domain.enums.TimeOfDay
import com.praktika.weatherhealth.domain.model.DiaryDateInfo
import com.praktika.weatherhealth.domain.model.DiaryEntry

data class CreateDiaryEntryPageUiModel(
    val diaryEntry: DiaryEntry = DiaryEntry(),
    val dateInfo: DiaryDateInfo,
    val openSymptoms: Boolean = false,
    val openAdditionalFeatures: Boolean = false,
    val showLoading: Boolean = false
)