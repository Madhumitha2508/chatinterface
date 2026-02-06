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
            ChatMessage(UUID.randomUUID().toString(), "Hey, Congratulation for order", false, "8:11 pm"),
            ChatMessage(UUID.randomUUID().toString(), "Hey! Where are you now?", true, "8:12 pm"),
            ChatMessage(UUID.randomUUID().toString(), "I'm coming, just wait...", false, "8:13 pm")
        ),
        "chat_2" to mutableListOf(
            ChatMessage(UUID.randomUUID().toString(), "Hi John!", true, "7:40 pm"),
            ChatMessage(UUID.randomUUID().toString(), "See you tomorrow", false, "7:45 pm")
        ),
        "chat_3" to mutableListOf(
            ChatMessage(UUID.randomUUID().toString(), "Where have you been?", true, "8:00 pm"),
            ChatMessage(UUID.randomUUID().toString(), "I'm waiting.", false, "8:13 pm")
        ),
        "chat_4" to mutableListOf(
            ChatMessage(UUID.randomUUID().toString(), "Let's catch up.", true, "7:00 pm"),
            ChatMessage(UUID.randomUUID().toString(), "Ill be Back", false, "7:45 pm")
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
