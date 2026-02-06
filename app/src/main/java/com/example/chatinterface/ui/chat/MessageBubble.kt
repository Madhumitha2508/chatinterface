package com.example.chatinterface.ui.chat

import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Reply
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chatinterface.model.ChatMessage
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun MessageBubble(
    message: ChatMessage,
    onSwipeToReply: () -> Unit = {}
) {
    val offsetX = remember { Animatable(0f) }
    val scope = rememberCoroutineScope()
    val swipeThreshold = 100f

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(6.dp)
    ) {
        // Reply Icon (Visible when swiping)
        if (offsetX.value > 0) {
            Icon(
                imageVector = Icons.Default.Reply,
                contentDescription = "Reply",
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = 16.dp)
                    .size(24.dp),
                tint = if (offsetX.value > swipeThreshold) Color(0xFF6C63FF) else Color.Gray
            )
        }

        Row(
            modifier = Modifier
                .offset { IntOffset(offsetX.value.roundToInt(), 0) }
                .fillMaxWidth()
                .draggable(
                    orientation = Orientation.Horizontal,
                    state = rememberDraggableState { delta ->
                        if (delta > 0 || offsetX.value > 0) {
                            scope.launch {
                                offsetX.snapTo((offsetX.value + delta).coerceIn(0f, 150f))
                            }
                        }
                    },
                    onDragStopped = {
                        if (offsetX.value > swipeThreshold) {
                            onSwipeToReply()
                        }
                        scope.launch {
                            offsetX.animateTo(0f)
                        }
                    }
                ),
            horizontalArrangement = if (message.isMe) Arrangement.End else Arrangement.Start
        ) {
            Column(
                modifier = Modifier
                    .background(
                        if (message.isMe) Color(0xFF6C63FF) else Color.White,
                        RoundedCornerShape(16.dp)
                    )
                    .padding(12.dp)
                    .widthIn(max = 260.dp)
            ) {
                // Display replied message if exists
                if (message.replyTo != null) {
                    Column(
                        modifier = Modifier
                            .background(
                                Color.Black.copy(alpha = 0.1f),
                                RoundedCornerShape(8.dp)
                            )
                            .padding(8.dp)
                            .fillMaxWidth()
                    ) {
                        Text(
                            text = if (message.replyTo.isMe) "You" else "A2D Nandha",
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                            fontSize = 12.sp,
                            color = if (message.isMe) Color.White else Color(0xFF6C63FF)
                        )
                        Text(
                            text = message.replyTo.text,
                            maxLines = 1,
                            fontSize = 12.sp,
                            color = if (message.isMe) Color.White.copy(alpha = 0.7f) else Color.Gray
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                }

                Text(
                    text = message.text,
                    color = if (message.isMe) Color.White else Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = message.time,
                    fontSize = 10.sp,
                    color = if (message.isMe) Color.White.copy(alpha = 0.7f) else Color.Gray,
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }
    }
}
