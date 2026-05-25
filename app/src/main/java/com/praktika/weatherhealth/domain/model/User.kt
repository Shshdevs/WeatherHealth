package com.praktika.weatherhealth.domain.model

import com.praktika.weatherhealth.domain.enums.UserHealthCategory
import kotlinx.datetime.LocalDate

data class User(
    val id: String = "",
    val email: String = "",
    val name: String = "",
    val healthCategory: UserHealthCategory = UserHealthCategory.GENERAL,
    val meteosensitivityScore: Int = 5,
    val country: String? = null,
    val city: String? = null,
    val createdAt: LocalDate? = null,
    val birthDate: LocalDate? = null,
    val profileFilled: Boolean = false
)