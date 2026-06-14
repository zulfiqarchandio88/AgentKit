package com.zulfiqar.agentkit.core.provider

import com.zulfiqar.agentkit.core.model.AgentMessage

interface AgentProvider {

    /**
     * Send full conversation history and return assistant reply.
     */
    suspend fun sendMessage(
        messages: List<AgentMessage>
    ): String
}