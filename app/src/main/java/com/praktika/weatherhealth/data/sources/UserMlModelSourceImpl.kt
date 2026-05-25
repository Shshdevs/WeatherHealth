package com.praktika.weatherhealth.data.sources

import com.google.firebase.firestore.FirebaseFirestore
import com.praktika.weatherhealth.data.dto.UserMlModelDto
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class UserMlModelSourceImpl(private val firestore: FirebaseFirestore) : UserMlModelSource {
    override fun getUserMlModel(userId: String): Flow<Result<UserMlModelDto>> {
        return callbackFlow {
            val listener = firestore.collection(USERS_COLLECTION)
                .document(userId)
                .collection(ML_MODEL_COLLECTION)
                .document(MAIN_DOCUMENT)
                .addSnapshotListener { snapshot, error ->
                    if (error != null){
                        trySend(Result.failure(error))
                        return@addSnapshotListener
                    }
                    val mlModel = snapshot?.toObject(UserMlModelDto::class.java)
                    if (mlModel != null){
                        trySend(Result.success(mlModel))
                    } else {
                        trySend(Result.failure(Exception("Model not found")))
                    }
                }
            awaitClose { listener.remove() }
        }
    }

    companion object {
        private const val USERS_COLLECTION = "users"
        private const val ML_MODEL_COLLECTION = "ml_model"
        private const val MAIN_DOCUMENT = "meta"
    }
}