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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import firebasedemo.composeapp.generated.resources.Res
import firebasedemo.composeapp.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    MaterialTheme {
        var showContent by remember { mutableStateOf(false) }
        val repository = remember { FirebaseRepository() }
        val text by repository.getString().collectAsStateWithLifecycle(initialValue = null)
        var functionsResult by remember {
            mutableStateOf("")
        }

        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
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
            Text("Firestore \n$text", textAlign = TextAlign.Center)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Functions \n$functionsResult", textAlign = TextAlign.Center)
        }
    }
}