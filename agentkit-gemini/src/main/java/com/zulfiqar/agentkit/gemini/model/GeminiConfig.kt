package com.zulfiqar.agentkit.gemini.model

data class GeminiConfig(
    val apiKey: String,
    val model: String = "gemini-1.5-pro",
    val baseUrl: String = "https://generativelanguage.googleapis.com/"
)