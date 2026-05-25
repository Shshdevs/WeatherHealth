package com.praktika.weatherhealth.domain.model

import com.praktika.weatherhealth.domain.enums.MlModelStatus
import kotlinx.datetime.LocalDate

data class UserMlModel(
    val modelType: String,
    val entriesCount: Int,
    val status: MlModelStatus,
    val updatedAt: LocalDate,
)