package com.example.chatinterface.repository

import com.example.chatinterface.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AuthRepository {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    fun signup(
        email: String,
        password: String,
        name: String,
        onResult: (Boolean, String?) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val userId = auth.currentUser?.uid ?: ""
                    val user = User(uid = userId, email = email, name = name)
                    db.collection("users").document(userId).set(user)
                        .addOnCompleteListener { firestoreTask ->
                            onResult(firestoreTask.isSuccessful, firestoreTask.exception?.message)
                        }
                } else {
                    onResult(false, task.exception?.message)
                }
            }
    }

    fun login(
        email: String,
        password: String,
        onResult: (Boolean, String?) -> Unit
    ) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                onResult(task.isSuccessful, task.exception?.message)
            }
    }

    fun isLoggedIn(): Boolean {
        return auth.currentUser != null
    }

    fun getUserId(): String? = auth.currentUser?.uid
    
    fun logout() {
        auth.signOut()
    }
}
