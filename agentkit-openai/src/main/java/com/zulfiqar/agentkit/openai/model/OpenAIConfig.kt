package com.zulfiqar.agentkit.openai.model

data class OpenAIConfig(
    val apiKey: String,
    val model: String = "gpt-4o-mini",
    val temperature: Double = 0.7,
    val baseUrl: String = "https://api.openai.com/v1/"
)