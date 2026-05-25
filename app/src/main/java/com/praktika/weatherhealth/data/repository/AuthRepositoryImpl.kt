package com.praktika.weatherhealth.data.repository

import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseUser
import com.praktika.weatherhealth.data.sources.AuthSource
import com.praktika.weatherhealth.domain.repository.AuthRepository
import kotlinx.coroutines.flow.StateFlow

class AuthRepositoryImpl(
    private val source: AuthSource,
) : AuthRepository {
    override val authState: StateFlow<FirebaseUser?> = source.authState

    override suspend fun googleAuth(idToken: String): Result<AuthResult> {
        return source.googleAuth(idToken)
    }

    override suspend fun signIn(
        email: String,
        password: String
    ): Result<AuthResult> {
        return source.signIn(email, password)
    }

    override suspend fun signUp(
        email: String,
        password: String
    ): Result<AuthResult> {
        return source.signUp(email, password)
    }

    override suspend fun logout(): Result<Unit> {
        return source.logout()
    }

    override suspend fun sendPasswordResetLink(email: String): Result<Unit> {
        return source.sendPasswordResetLink(email)
    }
}