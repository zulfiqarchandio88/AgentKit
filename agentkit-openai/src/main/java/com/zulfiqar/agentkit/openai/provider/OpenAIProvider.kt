package com.zulfiqar.agentkit.openai.provider

import com.zulfiqar.agentkit.core.model.AgentMessage
import com.zulfiqar.agentkit.core.provider.AgentProvider
import com.zulfiqar.agentkit.openai.api.OpenAIApi
import com.zulfiqar.agentkit.openai.api.OpenAIRequest
import com.zulfiqar.agentkit.openai.mapper.OpenAIMapper
import com.zulfiqar.agentkit.openai.model.OpenAIConfig

class OpenAIProvider(
    private val api: OpenAIApi,
    private val config: OpenAIConfig
) : AgentProvider {

    override suspend fun sendMessage(
        messages: List<AgentMessage>
    ): String {

        val request = OpenAIRequest(
            model = config.model,
            messages = OpenAIMapper.toDto(messages),
            temperature = config.temperature
        )

        val response = api.createChatCompletion(
            auth = "Bearer ${config.apiKey}",
            request = request
        )

        return OpenAIMapper.fromResponse(response)
    }
}