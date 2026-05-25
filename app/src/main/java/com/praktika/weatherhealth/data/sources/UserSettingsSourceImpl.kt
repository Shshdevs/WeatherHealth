package com.praktika.weatherhealth.data.sources

import com.google.firebase.firestore.FirebaseFirestore
import com.praktika.weatherhealth.data.dto.UserSettingsDto
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class UserSettingsSourceImpl(
    private val firestore: FirebaseFirestore,
) : UserSettingsSource {

    override fun observeUserSettings(userId: String): Flow<Result<UserSettingsDto>> {
        return callbackFlow {
            val listener = firestore.collection(USERS_COLLECTION)
                .document(userId)
                .collection(SETTINGS_COLLECTION)
                .document(MAIN_DOCUMENT)
                .addSnapshotListener { snapshot, error ->
                    if (error != null) {
                        trySend(Result.failure(error))
                        return@addSnapshotListener
                    }

                    val settings = snapshot?.toObject(UserSettingsDto::class.java)
                    trySend(Result.success(settings ?: UserSettingsDto()))
                }

            awaitClose { listener.remove() }
        }
    }

    override suspend fun updateUserSettings(
        userId: String,
        userSettings: UserSettingsDto,
    ): Result<Unit> {
        return try {
            firestore.collection(USERS_COLLECTION)
                .document(userId)
                .collection(SETTINGS_COLLECTION)
                .document(MAIN_DOCUMENT)
                .set(userSettings)
                .await()

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    companion object {
        const val USERS_COLLECTION = "users"
        const val SETTINGS_COLLECTION = "settings"
        const val MAIN_DOCUMENT = "main"
    }
}