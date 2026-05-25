package com.praktika.weatherhealth.data.sources

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import com.praktika.weatherhealth.data.dto.UserStatsDto
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class UserStatsSourceImpl(private val firestore: FirebaseFirestore) : UserStatsSource {
    override fun observeUserStats(userId: String): Flow<Result<UserStatsDto>> {
        return callbackFlow {
            val listener = firestore.collection(USERS_COLLECTION).document(userId)
                .collection(STATS_COLLECTION)
                .document(MAIN_DOC)
                .addSnapshotListener { snapshot, error ->
                    if (error != null) {
                        trySend(Result.failure(error))
                        return@addSnapshotListener
                    }
                    Log.d("Stats Debug", snapshot?.metadata.toString())
                    val userStats = snapshot?.toObject<UserStatsDto>(UserStatsDto::class.java)
                    if (userStats != null) {
                        trySend(Result.success(userStats))
                    } else {
                        trySend(Result.failure(Exception("Not found")))
                    }
                }
            awaitClose { listener.remove() }
        }
    }


    companion object {
        const val USERS_COLLECTION = "users"
        const val STATS_COLLECTION = "stats"
        const val MAIN_DOC = "main"
    }
}