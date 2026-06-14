package com.zulfiqar.agentkit.core.model

data class AgentMessage(
    val id: String,
    val role: AgentRole,
    val content: String,
    val timestamp: Long = System.currentTimeMillis()
)