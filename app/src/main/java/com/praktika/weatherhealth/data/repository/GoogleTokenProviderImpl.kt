package com.praktika.weatherhealth.data.repository

import android.content.Context
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.praktika.weatherhealth.R
import com.praktika.weatherhealth.domain.repository.GoogleTokenProvider

class GoogleTokenProviderImpl(
    private val context: Context
) : GoogleTokenProvider {

    override suspend fun getIdToken(): Result<String> = runCatching {

        val googleIdOption = GetGoogleIdOption.Builder()
            .setFilterByAuthorizedAccounts(false)
            .setServerClientId(
                context.getString(R.string.default_web_client_id)
            )
            .setAutoSelectEnabled(false)
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        val credentialManager = CredentialManager.create(context)

        val result = credentialManager.getCredential(
            request = request,
            context = context
        )

        val credential = result.credential

        val googleIdTokenCredential =
            GoogleIdTokenCredential.createFrom(credential.data)

        googleIdTokenCredential.idToken
    }
}