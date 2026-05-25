package com.praktika.weatherhealth.domain.usecases.datetime

import com.praktika.weatherhealth.domain.repository.DateTimeRepository

class GetTodayUseCase(private val dateTimeRepository: DateTimeRepository) {
    operator fun invoke() = dateTimeRepository.today()
}