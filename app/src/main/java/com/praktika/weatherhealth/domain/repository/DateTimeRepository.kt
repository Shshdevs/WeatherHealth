package com.praktika.weatherhealth.domain.repository

import com.praktika.weatherhealth.domain.model.DiaryDateInfo
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime

interface DateTimeRepository {
    fun nowDiaryDate(): DiaryDateInfo
    fun today(): LocalDate
    fun now(): LocalDateTime
}