package com.nikhil.here.firebasedemo.login

import platform.UIKit.UIViewController

actual class PlatformPresenter internal constructor(val controller: UIViewController)

class IosGoogleAuth(
) : GoogleAuth {

    override suspend fun signIn(signInParam: SignInParam): GoogleAuthUser {
        GIDSignIn.sharedInstance().presentingViewController = signInParam.presenter.controller
    }

    override suspend fun signOut(presenter: PlatformPresenter) {
        // iOS-specific implementation for sign-out
        // This is a placeholder; actual implementation will involve using Google Sign-In SDK for iOS
        throw NotImplementedError("Sign-Out for iOS is not implemented yet.")
    }
}