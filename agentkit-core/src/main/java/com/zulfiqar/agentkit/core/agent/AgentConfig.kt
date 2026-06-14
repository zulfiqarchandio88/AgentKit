package com.zulfiqar.agentkit.core.agent

data class AgentConfig(
    val systemPrompt: String? = null,
    val temperature: Float = 0.7f,
    val maxHistorySize: Int = 50
)