package com.zulfiqar.agentkit.ui.compose.component

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.zulfiqar.agentkit.core.model.AgentMessage
import com.zulfiqar.agentkit.core.model.AgentRole

@Composable
fun MessageList(
    messages: List<AgentMessage>,
    isTyping: Boolean,
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()

    // Auto-scroll when new messages arrive or typing starts
    LaunchedEffect(messages.size, isTyping) {
        val lastIndex = if (isTyping) messages.size else messages.size - 1
        if (lastIndex >= 0) {
            listState.animateScrollToItem(lastIndex)
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        state = listState,
        reverseLayout = false,
        contentPadding = PaddingValues(
            start = 12.dp,
            end = 12.dp,
            top = 16.dp,
            bottom = 80.dp // space for input field
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(
            items = messages,
            key = { message -> message.id }
        ) { message ->
            AnimatedVisibility(
                visible = true,
                enter = fadeIn() + slideInVertically(initialOffsetY = { 40 }),
                exit = fadeOut()
            ) {
                when (message.role) {
                    AgentRole.USER -> UserBubble(message)
                    AgentRole.ASSISTANT -> AssistantBubble(message)
                    else -> {}
                }
            }
        }

        if (isTyping) {
            item(key = "typing_indicator") {
                TypingIndicator()
            }
        }
    }
}