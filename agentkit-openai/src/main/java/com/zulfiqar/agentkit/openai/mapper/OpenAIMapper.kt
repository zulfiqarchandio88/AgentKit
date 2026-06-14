package com.zulfiqar.agentkit.openai.mapper

import com.zulfiqar.agentkit.core.model.AgentMessage
import com.zulfiqar.agentkit.core.model.AgentRole
import com.zulfiqar.agentkit.openai.api.OpenAIMessageDto
import com.zulfiqar.agentkit.openai.api.OpenAIResponse

object OpenAIMapper {

    fun toDto(messages: List<AgentMessage>): List<OpenAIMessageDto> {
        return messages.map {
            OpenAIMessageDto(
                role = when (it.role) {
                    AgentRole.USER -> "user"
                    AgentRole.ASSISTANT -> "assistant"
                    AgentRole.SYSTEM -> "system"
                },
                content = it.content
            )
        }
    }

    fun fromResponse(response: OpenAIResponse): String {
        return response.choices.firstOrNull()
            ?.message
            ?.content
            ?: ""
    }
}