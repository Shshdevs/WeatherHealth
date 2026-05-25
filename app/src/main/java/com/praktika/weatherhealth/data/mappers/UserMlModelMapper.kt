package com.praktika.weatherhealth.data.mappers

import androidx.compose.runtime.Composable
import com.praktika.weatherhealth.data.dto.UserMlModelDto
import com.praktika.weatherhealth.domain.model.UserMlModel
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Instant

fun UserMlModelDto.toDomain(): UserMlModel {
    return UserMlModel(
        modelType = modelType,
        entriesCount = entriesCount,
        status = status.toUserMlModelStatus(),
        updatedAt = Instant.fromEpochSeconds(
            epochSeconds = updatedAt.seconds,
            nanosecondAdjustment = updatedAt.nanoseconds.toLong()
        ).toLocalDateTime(TimeZone.currentSystemDefault()).date,
    )
}