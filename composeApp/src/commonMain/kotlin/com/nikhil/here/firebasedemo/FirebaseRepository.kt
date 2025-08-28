package com.nikhil.here.firebasedemo

import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.firestore.firestore
import dev.gitlive.firebase.functions.functions
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable



class FirebaseRepository {

    private val firestore = Firebase.firestore
    private val functions = Firebase.functions

    val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())

    fun getString() = flow<String> {
        firestore.collection("user").snapshots.collect {
            val outputString = it.documents.map { documentSnapshot ->
                documentSnapshot.data<User>()
            }

            emit(outputString.toString())
        }
    }

    fun makeHttpCall(onResult: (String) -> Unit)  {
        scope.launch {
            try {
                val result = functions.httpsCallable("helloWorld").invoke()
                println("result $result")
                onResult(result.data())
            } catch (e : Exception) {
                onResult(e.message.toString())
                println("Exception $e")
            }
        }
    }

}