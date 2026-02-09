package com.example.chatinterface.model

import com.google.firebase.firestore.Exclude
import com.google.firebase.firestore.PropertyName

data class ChatMessage(
    val id: String = "",
    val text: String = "",
    val senderId: String = "",
    val receiverId: String = "",
    val timestamp: Long = 0,
    val timeFormatted: String = "",
    val replyToId: String? = null,
    
    @get:Exclude
    val isMe: Boolean = false,

    @get:PropertyName("isRead")
    @set:PropertyName("isRead")
    var isRead: Boolean = false
)
