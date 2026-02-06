package com.example.chatinterface.model

import androidx.annotation.DrawableRes

data class ChatItem(
    val chatId: String,
    val name: String,
    val lastMessage: String,
    val time: String,
    val unreadCount: Int,
    @DrawableRes val profileImageRes: Int
)
