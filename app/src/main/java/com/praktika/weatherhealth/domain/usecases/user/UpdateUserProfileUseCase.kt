package com.praktika.weatherhealth.domain.usecases.user

import android.security.keystore.UserNotAuthenticatedException
import com.praktika.weatherhealth.domain.enums.UserHealthCategory
import com.praktika.weatherhealth.domain.repository.AuthRepository
import com.praktika.weatherhealth.domain.repository.UserRepository
import kotlinx.datetime.LocalDate

class UpdateUserProfileUseCase(
    private val authRepository: AuthRepository,
    private val userRepository: UserRepository,
) {
    suspend operator fun invoke(
        name: String,
        birthDate: String,
        category: UserHealthCategory,
        meteosensitivityScore: Int,
    ): Result<Unit> {
        val userId = authRepository.authState.value?.uid ?: return Result.failure(
            UserNotAuthenticatedException()
        )
        val user = userRepository.getUserIfExists(userId).getOrNull() ?: return Result.failure(
            UserNotAuthenticatedException()
        )
        return userRepository.updateUser(
            user.copy(
                id = userId,
                name = name,
                birthDate = birthDateToLocalDate(birthDate),
                healthCategory = category,
                meteosensitivityScore = meteosensitivityScore,
                profileFilled = true
            )
        )
    }

    private fun birthDateToLocalDate(input: String): LocalDate {
        val parts = input.split(".")

        require(parts.size == 3) {
            "Date must be in dd.MM.yyyy format"
        }

        return LocalDate(
            year = parts[2].toInt(),
            month = parts[1].toInt(),
            day = parts[0].toInt()
        )
    }
}