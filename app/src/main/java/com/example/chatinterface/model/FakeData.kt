package com.example.chatinterface.model

import java.util.UUID

object FakeData {

    val allChats = listOf(
        ChatItem(
            chatId = "chat_1",
            name = "Maddy",
            lastMessage = "I'm coming, just wait...",
            time = "8:13 pm",
            unreadCount = 2,
            profileImageRes = android.R.drawable.ic_menu_gallery
        ),
        ChatItem(
            chatId = "chat_2",
            name = "John",
            lastMessage = "See you tomorrow",
            time = "7:45 pm",
            unreadCount = 0,
            profileImageRes = android.R.drawable.ic_menu_gallery
        ),
        ChatItem(
            chatId = "chat_3",
            name = "Joe",
            lastMessage = "I'm waiting.",
            time = "8:13 pm",
            unreadCount = 2,
            profileImageRes = android.R.drawable.ic_menu_gallery
        ),
        ChatItem(
            chatId = "chat_4",
            name = "Dev",
            lastMessage = "Ill be Back",
            time = "7:45 pm",
            unreadCount = 0,
            profileImageRes = android.R.drawable.ic_menu_gallery
        )
    )

    private val messages = mutableMapOf(
        "chat_1" to mutableListOf(
            ChatMessage(
                id = UUID.randomUUID().toString(),
                text = "Hey, Congratulation for order",
                senderId = "other",
                receiverId = "me",
                timeFormatted = "8:11 pm"
            ),
            ChatMessage(
                id = UUID.randomUUID().toString(),
                text = "Hey! Where are you now?",
                senderId = "me",
                receiverId = "other",
                timeFormatted = "8:12 pm"
            ),
            ChatMessage(
                id = UUID.randomUUID().toString(),
                text = "I'm coming, just wait...",
                senderId = "other",
                receiverId = "me",
                timeFormatted = "8:13 pm"
            )
        ),
        "chat_2" to mutableListOf(
            ChatMessage(
                id = UUID.randomUUID().toString(),
                text = "Hi John!",
                senderId = "me",
                receiverId = "other",
                timeFormatted = "7:40 pm"
            ),
            ChatMessage(
                id = UUID.randomUUID().toString(),
                text = "See you tomorrow",
                senderId = "other",
                receiverId = "me",
                timeFormatted = "7:45 pm"
            )
        ),
        "chat_3" to mutableListOf(
            ChatMessage(
                id = UUID.randomUUID().toString(),
                text = "Where have you been?",
                senderId = "me",
                receiverId = "other",
                timeFormatted = "8:00 pm"
            ),
            ChatMessage(
                id = UUID.randomUUID().toString(),
                text = "I'm waiting.",
                senderId = "other",
                receiverId = "me",
                timeFormatted = "8:13 pm"
            )
        ),
        "chat_4" to mutableListOf(
            ChatMessage(
                id = UUID.randomUUID().toString(),
                text = "Let's catch up.",
                senderId = "me",
                receiverId = "other",
                timeFormatted = "7:00 pm"
            ),
            ChatMessage(
                id = UUID.randomUUID().toString(),
                text = "Ill be Back",
                senderId = "other",
                receiverId = "me",
                timeFormatted = "7:45 pm"
            )
        )
    )

    fun getMessagesForChat(chatId: String): List<ChatMessage> {
        return messages[chatId]?.toList() ?: emptyList()
    }

    fun getChat(chatId: String): ChatItem? {
        return allChats.find { it.chatId == chatId }
    }

    fun addMessage(chatId: String, message: ChatMessage) {
        messages[chatId]?.add(message)
    }
}
