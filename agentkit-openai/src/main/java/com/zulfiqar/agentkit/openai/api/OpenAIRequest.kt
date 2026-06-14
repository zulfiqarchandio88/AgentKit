package com.zulfiqar.agentkit.openai.api

data class OpenAIRequest(
    val model: String,
    val messages: List<OpenAIMessageDto>,
    val temperature: Double = 0.7
)