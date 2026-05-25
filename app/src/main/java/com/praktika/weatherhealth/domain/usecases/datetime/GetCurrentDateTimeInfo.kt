package com.praktika.weatherhealth.domain.usecases.datetime

import com.praktika.weatherhealth.domain.repository.DateTimeRepository

class GetCurrentDateTimeInfo(
    private val dateTimeRepository: DateTimeRepository,
) {
    operator fun invoke() = dateTimeRepository.nowDiaryDate()
}