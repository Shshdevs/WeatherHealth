package com.praktika.weatherhealth.domain.usecases.auth

import com.google.firebase.auth.FirebaseUser
import com.praktika.weatherhealth.domain.repository.AuthRepository
import kotlinx.coroutines.flow.StateFlow

class GetAuthStateUseCase(private val authRepository: AuthRepository) {
    operator fun invoke(): StateFlow<FirebaseUser?> {
        return authRepository.authState
    }
}