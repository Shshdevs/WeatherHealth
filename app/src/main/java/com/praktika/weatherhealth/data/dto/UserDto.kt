package com.praktika.weatherhealth.data.dto

import com.google.firebase.Timestamp
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val token: String? = null,
    val health_category: String = "GENERAL",
    val meteosensitivity_score: Int = 5,
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val createdAt: @Contextual Timestamp = Timestamp.now(),
    val birthDate: @Contextual Timestamp = Timestamp.now(),
    val profileFilled: Boolean = true
)