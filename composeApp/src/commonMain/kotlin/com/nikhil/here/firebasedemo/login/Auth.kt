package com.nikhil.here.firebasedemo.login

data class GoogleAuthUser(
    val idToken: String?
)

sealed class AuthError : Throwable() {
    data object Cancelled : AuthError()
    data class Failure(val reason: String) : AuthError()
}

interface GoogleAuth {
    suspend fun signIn(signInParam: SignInParam): GoogleAuthUser
    suspend fun signOut(presenter: PlatformPresenter)
}

data class GoogleAuthConfig(
    val webClientId: String,
)

expect class PlatformPresenter

data class SignInParam(
    val config: GoogleAuthConfig,
    val presenter: PlatformPresenter
)

