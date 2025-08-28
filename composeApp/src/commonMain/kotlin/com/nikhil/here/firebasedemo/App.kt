package com.nikhil.here.firebasedemo

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nikhil.here.firebasedemo.login.GoogleAuth
import com.nikhil.here.firebasedemo.login.GoogleAuthConfig
import com.nikhil.here.firebasedemo.login.SignInParam
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import firebasedemo.composeapp.generated.resources.Res
import firebasedemo.composeapp.generated.resources.compose_multiplatform
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.launch

@Composable
@Preview
fun App(
    auth: GoogleAuth,
    signInParam: SignInParam
) {
    MaterialTheme {
        var showContent by remember { mutableStateOf(false) }
        val repository = remember { FirebaseRepository() }
        val text by repository.getString().collectAsStateWithLifecycle(initialValue = null)
        val user by repository.user.collectAsStateWithLifecycle(initialValue = null)
        var functionsResult by remember { mutableStateOf("") }
        var loginToken by remember { mutableStateOf("") }

        val scope = rememberCoroutineScope()

        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            /**
             * Firebase Firestore
             */
            Text("Firestore \n$text", textAlign = TextAlign.Center)
            HorizontalDivider()
            Spacer(modifier = Modifier.height(8.dp))

            /**
             * Cloud Functions
             */
            Text("Functions \n$functionsResult", textAlign = TextAlign.Center)
            Button(
                onClick = {
                    showContent = !showContent
                    functionsResult = "loading"
                    repository.makeHttpCall(onResult = {
                        functionsResult = it
                    })
                }
            ) {
                Text("Click me!")
            }
            HorizontalDivider()
            Spacer(modifier = Modifier.height(8.dp))

            /**
             * Firebase Auth
             */
            user?.let {
                Text("${it.displayName}\n${it.email}", textAlign = TextAlign.Center)
            }


            if (user == null) {
                Button(
                    onClick = {
                        scope.launch(Dispatchers.IO) {
                            val googleAuthUser = auth.signIn(signInParam)
                            repository.signInWithToken(googleAuthUser.idToken.orEmpty())
                        }
                    }
                ) {
                    Text("LOGIN")
                }
            } else {
                Button(
                    onClick = {
                        scope.launch(Dispatchers.IO) {
                            auth.signOut(signInParam.presenter)
                            repository.signOut()
                        }
                    }
                ) {
                    Text("LOGOUT")
                }
            }

            HorizontalDivider()
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}