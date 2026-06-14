package com.zulfiqar.agentkit.ui.compose.state

import com.zulfiqar.agentkit.core.model.AgentMessage

data class ChatUiState(
    val messages: List<AgentMessage> = emptyList(),
    val isTyping: Boolean = false,
    val input: String = "",
    val error: String? = null
)