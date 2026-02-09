package com.example.chatinterface.ui.chat

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.chatinterface.model.ChatItem
import com.example.chatinterface.viewModel.AuthViewModel
import com.example.chatinterface.viewModel.ChatViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatListScreen(
    onChatClick: (String, String) -> Unit,
    onLogout: () -> Unit, // Added logout callback
    viewModel: ChatViewModel = viewModel(),
    authViewModel: AuthViewModel = viewModel()
) {
    val chatList by viewModel.chatList.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Connect Messenger",
                        color = Color(0xFF6C63FF),
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )
                },
                actions = {
                    IconButton(onClick = {
                        authViewModel.logout()
                        onLogout()
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                            contentDescription = "Logout",
                            tint = Color.Gray
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        if (chatList.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "No other users found.",
                    color = Color.Gray
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                items(chatList) { entry ->
                    val chatItem = ChatItem(
                        chatId = entry.user.uid,
                        name = entry.user.name,
                        lastMessage = entry.lastMessage,
                        time = "",
                        unreadCount = entry.unreadCount,
                        profileImageRes = android.R.drawable.ic_menu_gallery
                    )
                    
                    ChatListItem(
                        chat = chatItem,
                        onClick = { onChatClick(entry.user.uid, entry.user.name) }
                    )
                }
            }
        }
    }
}
