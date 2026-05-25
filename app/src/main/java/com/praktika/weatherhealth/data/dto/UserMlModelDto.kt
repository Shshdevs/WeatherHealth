package com.praktika.weatherhealth.data.dto

import com.google.firebase.Timestamp
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable

@Serializable
data class UserMlModelDto(
    val modelType: String = "LogisticRegression",
    val entriesCount: Int = 0,
    val status: String = "NOT_TRAINED",
    val updatedAt: @Contextual Timestamp = Timestamp.now()
)