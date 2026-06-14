package com.zulfiqar.agentkit.core.model

data class ChatSession(
    val id: String,
    val title: String? = null,
    val messages: List<AgentMessage> = emptyList(),
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)