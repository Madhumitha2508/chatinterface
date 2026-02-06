package com.example.chatinterface.model

data class ChatMessage(
    val id: String,
    val text: String,
    val isMe: Boolean,
    val time: String,
    val replyTo: ChatMessage? = null
)
