package com.gymcheckin.app.auth

import android.content.Context
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.tasks.await

/**
 * Login com Google usando a API atual do Android (Credential Manager) em vez
 * da antiga GoogleSignInClient, ligada ao Firebase Authentication.
 */
class GoogleSignInHelper(private val context: Context) {

    private val credentialManager = CredentialManager.create(context)

    /** Retorna (email, nome) da conta Google autenticada com sucesso no Firebase. */
    suspend fun signIn(webClientId: String): Result<Pair<String, String>> = runCatching {
        val option = GetGoogleIdOption.Builder()
            .setFilterByAuthorizedAccounts(false)
            .setServerClientId(webClientId)
            .setAutoSelectEnabled(false)
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(option)
            .build()

        val response = credentialManager.getCredential(context, request)
        val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(response.credential.data)

        val firebaseCredential = GoogleAuthProvider.getCredential(googleIdTokenCredential.idToken, null)
        val authResult = FirebaseAuth.getInstance().signInWithCredential(firebaseCredential).await()
        val firebaseUser = authResult.user
            ?: throw IllegalStateException("Não foi possível autenticar com o Google.")

        val email = firebaseUser.email ?: googleIdTokenCredential.id
        val nome = firebaseUser.displayName
            ?: googleIdTokenCredential.displayName
            ?: email.substringBefore("@")

        email to nome
    }
}
