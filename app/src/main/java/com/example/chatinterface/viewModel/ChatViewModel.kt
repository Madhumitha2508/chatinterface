package com.example.chatinterface.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.chatinterface.model.ChatMessage
import com.example.chatinterface.model.User
import com.example.chatinterface.repository.ChatRepository
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

data class ChatListEntry(
    val user: User,
    val unreadCount: Int,
    val lastMessage: String
)

class ChatViewModel : ViewModel() {

    private val repository = ChatRepository()
    private var currentOtherUserId: String? = null

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages

    private val _chatName = MutableStateFlow("")
    val chatName: StateFlow<String> = _chatName

    private val _replyingTo = MutableStateFlow<ChatMessage?>(null)
    val replyingTo: StateFlow<ChatMessage?> = _replyingTo

    private val _chatList = MutableStateFlow<List<ChatListEntry>>(emptyList())
    val chatList: StateFlow<List<ChatListEntry>> = _chatList

    init {
        loadChatList()
    }

    private fun loadChatList() {
        viewModelScope.launch {
            combine(
                repository.getUsers(),
                repository.getAllMyMessages()
            ) { users, messages ->
                users.map { user ->
                    val userMessages = messages.filter { it.senderId == user.uid }
                    ChatListEntry(
                        user = user,
                        unreadCount = userMessages.count { !it.isRead },
                        lastMessage = userMessages.lastOrNull()?.text ?: "Tap to chat"
                    )
                }
            }.collectLatest { 
                _chatList.value = it 
            }
        }
    }

    fun initChat(otherUserId: String, otherUserName: String = "Chat") {
        currentOtherUserId = otherUserId
        _chatName.value = otherUserName
        
        viewModelScope.launch {
            val currentUserId = getCurrentUserId()
            repository.getMessages(otherUserId).collectLatest { list ->
                _messages.value = list.map { it.copy(isMe = it.senderId == currentUserId) }
                // Mark messages as read whenever the list updates and we're in the chat
                repository.markMessagesAsRead(otherUserId)
            }
        }
    }

    fun setReplyingTo(message: ChatMessage?) {
        _replyingTo.value = message
    }

    fun sendMessage(text: String) {
        val otherUserId = currentOtherUserId ?: return
        if (text.isBlank()) return

        repository.sendMessage(
            receiverId = otherUserId,
            text = text,
            replyToId = _replyingTo.value?.id
        )
        _replyingTo.value = null
    }
    
    fun getCurrentUserId(): String = FirebaseAuth.getInstance().currentUser?.uid ?: ""
}
