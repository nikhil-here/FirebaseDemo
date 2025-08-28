package com.nikhil.here.firebasedemo.login

import android.app.Activity
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential

actual class PlatformPresenter internal constructor(val activity: Activity)

class AndroidGoogleAuth(
) : GoogleAuth {

    override suspend fun signIn(signInParam: SignInParam): GoogleAuthUser {
        val signInWithGoogleOption = GetSignInWithGoogleOption
            .Builder(signInParam.config.webClientId)
            .build()
        val request = GetCredentialRequest.Builder()
            .addCredentialOption(signInWithGoogleOption)
            .build()
        val presentActivity = signInParam.presenter.activity
        val result = CredentialManager.create(presentActivity).getCredential(
            context = presentActivity,
            request = request
        )
        val customCredential = result.credential as CustomCredential
        val user = GoogleAuthUser(
            idToken = GoogleIdTokenCredential.createFrom(customCredential.data).idToken
        )
        return user
    }

    override suspend fun signOut(presenter: PlatformPresenter) {
        CredentialManager.create(presenter.activity).clearCredentialState(
            ClearCredentialStateRequest()
        )
    }
}