package com.praktika.weatherhealth.data.sources

import com.praktika.weatherhealth.domain.model.DiaryDateInfo
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime

interface DateProvider {
    fun nowDiaryDate(): DiaryDateInfo
    fun today(): LocalDate
    fun now(): LocalDateTime
}