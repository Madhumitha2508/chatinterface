package com.example.chatinterface.ui.chat

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import com.example.chatinterface.model.ChatMessage

@Composable
fun MessagesList(
    messages: List<ChatMessage>,
    onReply: (ChatMessage) -> Unit,
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    LazyColumn(
        modifier = modifier,
        state = listState
    ) {
        items(messages) { message ->
            MessageBubble(
                message = message,
                allMessages = messages,
                onSwipeToReply = { onReply(message) }
            )
        }
    }
}
