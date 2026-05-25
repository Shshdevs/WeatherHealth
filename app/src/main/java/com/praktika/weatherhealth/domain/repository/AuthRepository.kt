package com.praktika.weatherhealth.domain.repository

import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.StateFlow

interface AuthRepository {
    val authState: StateFlow<FirebaseUser?>
    suspend fun googleAuth(idToken: String): Result<AuthResult>
    suspend fun signIn(email: String, password: String): Result<AuthResult>
    suspend fun signUp(email: String, password: String): Result<AuthResult>
    suspend fun logout(): Result<Unit>
    suspend fun sendPasswordResetLink(email: String): Result<Unit>
}