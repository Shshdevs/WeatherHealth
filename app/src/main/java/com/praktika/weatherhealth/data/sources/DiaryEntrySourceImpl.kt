package com.praktika.weatherhealth.data.sources

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.praktika.weatherhealth.data.dto.DiaryEntryDto
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class DiaryEntrySourceImpl(private val firestore: FirebaseFirestore) : DiaryEntrySource {

    override fun observeDiaryEntries(userId: String): Flow<Result<List<DiaryEntryDto>>> {
        return callbackFlow {
            val listener = firestore.collection(USERS_COLLECTION)
                .document(userId)
                .collection(DIARY_COLLECTION)
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .addSnapshotListener { snapshot, error ->
                    Log.d("Diary Entries", "snapshot=${snapshot != null}, error=${error?.message}", error)

                    Log.d("Diary Entries", snapshot?.documents.toString())
                    if (error != null) {
                        trySend(Result.failure(error))
                        return@addSnapshotListener
                    }

                    val entries = snapshot?.documents.orEmpty().mapNotNull { document ->
                        runCatching {
                            document.toObject(DiaryEntryDto::class.java)
                                ?.copy(id = document.id)
                        }.getOrNull()
                    }

                    trySend(Result.success(entries))
                }

            awaitClose {
                listener.remove()
            }
        }
    }

    companion object {
        const val USERS_COLLECTION = "users"
        const val DIARY_COLLECTION = "diary_entries"
    }
}