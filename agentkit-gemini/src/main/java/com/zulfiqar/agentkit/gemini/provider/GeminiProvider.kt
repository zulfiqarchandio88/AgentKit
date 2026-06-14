package com.zulfiqar.agentkit.gemini.provider

import com.zulfiqar.agentkit.core.model.AgentMessage
import com.zulfiqar.agentkit.core.provider.AgentProvider
import com.zulfiqar.agentkit.gemini.api.GeminiApi
import com.zulfiqar.agentkit.gemini.api.GeminiRequest
import com.zulfiqar.agentkit.gemini.mapper.GeminiMapper
import com.zulfiqar.agentkit.gemini.model.GeminiConfig

class GeminiProvider(
    private val api: GeminiApi,
    private val config: GeminiConfig
) : AgentProvider {

    override suspend fun sendMessage(
        messages: List<AgentMessage>
    ): String {

        val lastUserMessage = messages.lastOrNull()?.content ?: ""

        val request = GeminiRequest(
            contents = listOf(
                GeminiRequest.Content(
                    parts = listOf(
                        GeminiRequest.Part(lastUserMessage)
                    )
                )
            )
        )

        val response = api.generateContent(
            apiKey = config.apiKey,
            model = config.model,
            request = request
        )

        return GeminiMapper.extractText(response)
    }
}