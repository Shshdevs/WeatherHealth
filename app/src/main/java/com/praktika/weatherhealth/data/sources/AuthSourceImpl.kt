package com.praktika.weatherhealth.data.sources

import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.cancellation.CancellationException
import kotlin.coroutines.resume

class AuthSourceImpl(private val firebaseAuth: FirebaseAuth) : AuthSource {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)

    override val authState: StateFlow<FirebaseUser?> =
        callbackFlow {
            val listener = FirebaseAuth.AuthStateListener { auth ->
                trySend(auth.currentUser)
            }

            firebaseAuth.addAuthStateListener(listener)

            trySend(firebaseAuth.currentUser)

            awaitClose {
                firebaseAuth.removeAuthStateListener(listener)
            }
        }.stateIn(
            scope = scope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = firebaseAuth.currentUser
        )

    override suspend fun googleAuth(idToken: String): Result<AuthResult> = runCatching {
        require(idToken.isNotBlank()) {
            "Google idToken is blank"
        }
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        val result = firebaseAuth
            .signInWithCredential(credential)
            .awaitResult()
            .getOrThrow()
        result
    }

    override suspend fun signIn(
        email: String,
        password: String,
    ): Result<AuthResult> = runCatching {
        firebaseAuth.createUserWithEmailAndPassword(email, password)
            .awaitResult().getOrThrow()
    }

    override suspend fun signUp(
        email: String,
        password: String,
    ): Result<AuthResult> = runCatching {
        firebaseAuth.createUserWithEmailAndPassword(email, password)
            .awaitResult().getOrThrow()
    }

    override suspend fun logout(): Result<Unit> = runCatching {
        firebaseAuth.signOut()
    }

    override suspend fun sendPasswordResetLink(email: String): Result<Unit>  = runCatching {
        firebaseAuth.sendPasswordResetEmail(email).awaitResult().getOrThrow()
    }

    private suspend fun <T> com.google.android.gms.tasks.Task<T>.awaitResult(): Result<T> {
        return suspendCancellableCoroutine { continuation ->
            addOnSuccessListener { result ->
                continuation.resume(Result.success(result))
            }

            addOnFailureListener { exception ->
                continuation.resume(Result.failure(exception))
            }

            addOnCanceledListener {
                continuation.resume(Result.failure(CancellationException("Firebase task was cancelled")))
            }
        }
    }
}