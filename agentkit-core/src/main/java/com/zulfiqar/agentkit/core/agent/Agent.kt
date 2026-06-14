package com.zulfiqar.agentkit.core.agent

import com.zulfiqar.agentkit.core.model.AgentMessage
import com.zulfiqar.agentkit.core.model.AgentRole
import com.zulfiqar.agentkit.core.provider.AgentProvider
import com.zulfiqar.agentkit.core.util.IdGenerator
import com.zulfiqar.agentkit.core.util.TimeProvider

class Agent(
    private val provider: AgentProvider,
    private val config: AgentConfig = AgentConfig()
) {

    private val messages = mutableListOf<AgentMessage>()

    init {
        config.systemPrompt?.let {
            messages.add(
                AgentMessage(
                    id = IdGenerator.newId(),
                    role = AgentRole.SYSTEM,
                    content = it,
                    timestamp = TimeProvider.now()
                )
            )
        }
    }

    fun getMessages(): List<AgentMessage> = messages.toList()

    suspend fun send(text: String): AgentMessage {

        val userMessage = AgentMessage(
            id = IdGenerator.newId(),
            role = AgentRole.USER,
            content = text,
            timestamp = TimeProvider.now()
        )

        messages.add(userMessage)

        trimHistory()

        val response = provider.sendMessage(messages)

        val assistantMessage = AgentMessage(
            id = IdGenerator.newId(),
            role = AgentRole.ASSISTANT,
            content = response,
            timestamp = TimeProvider.now()
        )

        messages.add(assistantMessage)

        return assistantMessage
    }

    fun clear() {
        messages.clear()

        config.systemPrompt?.let {
            messages.add(
                AgentMessage(
                    id = IdGenerator.newId(),
                    role = AgentRole.SYSTEM,
                    content = it,
                    timestamp = TimeProvider.now()
                )
            )
        }
    }

    private fun trimHistory() {
        val max = config.maxHistorySize
        if (messages.size > max) {
            val systemMessages = messages.filter {
                it.role == AgentRole.SYSTEM
            }

            val other = messages.filter {
                it.role != AgentRole.SYSTEM
            }.takeLast(max)

            messages.clear()
            messages.addAll(systemMessages + other)
        }
    }
}