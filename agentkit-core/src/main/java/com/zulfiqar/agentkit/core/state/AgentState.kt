package com.zulfiqar.agentkit.core.state

import com.zulfiqar.agentkit.core.model.AgentMessage

data class AgentState(
    val messages: List<AgentMessage> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)