package com.example.chatinterface.ui.chat

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chatinterface.model.ChatItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatListScreen(
    onChatClick: (String) -> Unit
) {
    var selectedFilter by remember { mutableStateOf("All") }

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Text(
                            "Connect Messenger",
                            color = Color(0xFF6C63FF), // Bluish-purple
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp
                        )
                    }
                )
                
                // Filter Options
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = selectedFilter == "All",
                        onClick = { selectedFilter = "All" },
                        label = { Text("All") },
                        shape = RoundedCornerShape(20.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(0xFF6C63FF).copy(alpha = 0.1f),
                            selectedLabelColor = Color(0xFF6C63FF)
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selectedFilter == "All",
                            borderColor = Color.LightGray,
                            selectedBorderColor = Color(0xFF6C63FF)
                        )
                    )
                    
                    FilterChip(
                        selected = selectedFilter == "Unread",
                        onClick = { selectedFilter = "Unread" },
                        label = { Text("Unread") },
                        shape = RoundedCornerShape(20.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(0xFF6C63FF).copy(alpha = 0.1f),
                            selectedLabelColor = Color(0xFF6C63FF)
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selectedFilter == "Unread",
                            borderColor = Color.LightGray,
                            selectedBorderColor = Color(0xFF6C63FF)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        // 🔹 Fake data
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

        val displayedChats = if (selectedFilter == "Unread") {
            allChats.filter { it.unreadCount > 0 }
        } else {
            allChats
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            items(displayedChats) { chat ->
                ChatListItem(
                    chat = chat,
                    onClick = { onChatClick(chat.chatId) }
                )
            }
        }
    }
}
