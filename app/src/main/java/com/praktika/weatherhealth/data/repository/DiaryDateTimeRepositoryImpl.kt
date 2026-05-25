package com.praktika.weatherhealth.data.repository

import com.praktika.weatherhealth.data.sources.DateProvider
import com.praktika.weatherhealth.domain.model.DiaryDateInfo
import com.praktika.weatherhealth.domain.repository.DateTimeRepository
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime

class DiaryDateTimeRepositoryImpl(private val provider: DateProvider) : DateTimeRepository {
    override fun nowDiaryDate(): DiaryDateInfo {
        return provider.nowDiaryDate()
    }

    override fun today(): LocalDate {
        return provider.today()
    }

    override fun now(): LocalDateTime {
        return provider.now()
    }
}