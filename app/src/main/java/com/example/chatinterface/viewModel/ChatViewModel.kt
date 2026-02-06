package com.example.chatinterface.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.chatinterface.model.ChatMessage
import com.example.chatinterface.model.FakeData
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class ChatViewModel : ViewModel() {

    private var currentChatId: String? = null

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages

    private val _chatName = MutableStateFlow("")
    val chatName: StateFlow<String> = _chatName

    private val _replyingTo = MutableStateFlow<ChatMessage?>(null)
    val replyingTo: StateFlow<ChatMessage?> = _replyingTo

    fun initChat(chatId: String) {
        currentChatId = chatId
        val chat = FakeData.getChat(chatId)
        _chatName.value = chat?.name ?: "Unknown"
        _messages.value = FakeData.getMessagesForChat(chatId)
    }

    private fun getCurrentTime(): String {
        return SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date())
    }

    fun setReplyingTo(message: ChatMessage?) {
        _replyingTo.value = message
    }

    fun sendMessage(text: String) {
        if (text.isBlank() || currentChatId == null) return

        val myMessage = ChatMessage(
            id = UUID.randomUUID().toString(),
            text = text,
            isMe = true,
            time = getCurrentTime(),
            replyTo = _replyingTo.value
        )

        _messages.value = _messages.value + myMessage
        FakeData.addMessage(currentChatId!!, myMessage)
        _replyingTo.value = null
        simulateReply()
    }

    private fun simulateReply() {
        viewModelScope.launch {
            delay(1500)
            val reply = ChatMessage(
                id = UUID.randomUUID().toString(),
                text = "Okay, I’m on my way 👍",
                isMe = false,
                time = getCurrentTime()
            )
            _messages.value = _messages.value + reply
            currentChatId?.let { FakeData.addMessage(it, reply) }
        }
    }
}
