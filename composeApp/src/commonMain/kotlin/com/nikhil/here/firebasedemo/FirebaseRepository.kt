package com.nikhil.here.firebasedemo

import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.firestore.firestore
import kotlinx.coroutines.flow.flow
import kotlinx.serialization.Serializable



class FirebaseRepository {

    private val firestore = Firebase.firestore

    fun getString() = flow<String> {
        firestore.collection("user").snapshots.collect {
            val outputString = it.documents.map { documentSnapshot ->
                documentSnapshot.data<User>()
            }

            emit(outputString.toString())
        }
    }

}