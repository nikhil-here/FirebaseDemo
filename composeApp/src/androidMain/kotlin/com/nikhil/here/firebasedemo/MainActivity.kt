package com.nikhil.here.firebasedemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.nikhil.here.firebasedemo.login.AndroidGoogleAuth
import com.nikhil.here.firebasedemo.login.GoogleAuth
import com.nikhil.here.firebasedemo.login.GoogleAuthConfig
import com.nikhil.here.firebasedemo.login.PlatformPresenter
import com.nikhil.here.firebasedemo.login.SignInParam

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            App(
                auth = AndroidGoogleAuth(),
                signInParam = SignInParam(
                    config = GoogleAuthConfig(
                        webClientId = "330034242825-k19lqd4gaooub32pi9udoqv5godhvqos.apps.googleusercontent.com",
                    ),
                    presenter = PlatformPresenter(this)
                )
            )
        }
    }
}