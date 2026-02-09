package com.example.chatinterface.repository

import android.util.Log
import com.example.chatinterface.model.ChatMessage
import com.example.chatinterface.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class ChatRepository {
    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    fun getUsers(): Flow<List<User>> = callbackFlow {
        val currentUserId = auth.currentUser?.uid
        val subscription = db.collection("users")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    Log.e("ChatRepository", "Error fetching users: ${error.message}")
                    trySend(emptyList())
                    return@addSnapshotListener
                }
                val users = snapshot?.documents?.mapNotNull { it.toObject(User::class.java) }
                    ?.filter { it.uid != currentUserId } ?: emptyList()
                trySend(users)
            }
        awaitClose { subscription.remove() }
    }

    fun getMessages(otherUserId: String): Flow<List<ChatMessage>> = callbackFlow {
        val currentUserId = auth.currentUser?.uid ?: run {
            trySend(emptyList())
            return@callbackFlow
        }

        val subscription = db.collection("messages")
            .orderBy("timestamp", Query.Direction.ASCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    Log.e("ChatRepository", "Error fetching messages: ${error.message}")
                    trySend(emptyList())
                    return@addSnapshotListener
                }
                
                val messages = snapshot?.documents?.mapNotNull { it.toObject(ChatMessage::class.java) }
                    ?.filter {
                        (it.senderId == currentUserId && it.receiverId == otherUserId) ||
                        (it.senderId == otherUserId && it.receiverId == currentUserId)
                    } ?: emptyList()
                
                trySend(messages)
            }
        awaitClose { subscription.remove() }
    }

    // Function to get ALL messages to count unread for each user
    fun getAllMyMessages(): Flow<List<ChatMessage>> = callbackFlow {
        val currentUserId = auth.currentUser?.uid ?: run {
            trySend(emptyList())
            return@callbackFlow
        }

        val subscription = db.collection("messages")
            .whereEqualTo("receiverId", currentUserId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(emptyList())
                    return@addSnapshotListener
                }
                val messages = snapshot?.documents?.mapNotNull { it.toObject(ChatMessage::class.java) } ?: emptyList()
                trySend(messages)
            }
        awaitClose { subscription.remove() }
    }

    fun markMessagesAsRead(senderId: String) {
        val currentUserId = auth.currentUser?.uid ?: return
        db.collection("messages")
            .whereEqualTo("senderId", senderId)
            .whereEqualTo("receiverId", currentUserId)
            .whereEqualTo("isRead", false)
            .get()
            .addOnSuccessListener { snapshot ->
                for (doc in snapshot.documents) {
                    doc.reference.update("isRead", true)
                }
            }
    }

    fun sendMessage(receiverId: String, text: String, replyToId: String? = null) {
        val currentUserId = auth.currentUser?.uid ?: return
        val messageId = db.collection("messages").document().id
        val timestamp = System.currentTimeMillis()

        val message = ChatMessage(
            id = messageId,
            text = text,
            senderId = currentUserId,
            receiverId = receiverId,
            timestamp = timestamp,
            timeFormatted = java.text.SimpleDateFormat("h:mm a", java.util.Locale.getDefault()).format(java.util.Date(timestamp)),
            replyToId = replyToId,
            isRead = false // New message is always unread
        )

        db.collection("messages").document(messageId).set(message)
    }
}
