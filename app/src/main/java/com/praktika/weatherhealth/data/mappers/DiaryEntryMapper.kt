package com.praktika.weatherhealth.data.mappers

import com.praktika.weatherhealth.data.dto.DiaryEntryDto
import com.praktika.weatherhealth.domain.model.DiaryEntry

fun DiaryEntryDto.toDomain(): DiaryEntry {
    return DiaryEntry(
        id = id,
        createdAt = createdAt,
        localDate = localDate,
        localTime = localTime,
        hour = hour,
        timeOfDay = timeOfDay.toTimeOfDay(),

        wellbeingScore = wellbeingScore,
        activityLevel = activityLevel.toActivityLevel(),
        stressScore = stressScore,
        sleepHours = sleepHours,
        pulse = pulse,

        symptoms = symptoms.mapNotNull { it.toSymptomOrNull() },

        waterLiters = waterLiters,
        caffeineCups = caffeineCups,

        medicationsTaken = medicationsTaken
    )
}

fun DiaryEntry.toDto(): DiaryEntryDto {
    return DiaryEntryDto(
        id = id,
        localDate = localDate,
        localTime = localTime,
        hour = hour,
        timeOfDay = timeOfDay.name,

        wellbeingScore = wellbeingScore,
        activityLevel = activityLevel.name,
        stressScore = stressScore,
        sleepHours = sleepHours,
        pulse = pulse,

        symptoms = symptoms.map { it.name },

        waterLiters = waterLiters,
        caffeineCups = caffeineCups,

        medicationsTaken = medicationsTaken
    )
}