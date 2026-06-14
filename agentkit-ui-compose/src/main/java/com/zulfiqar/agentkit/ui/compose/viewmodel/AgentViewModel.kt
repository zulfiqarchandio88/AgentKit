package com.zulfiqar.agentkit.ui.compose.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zulfiqar.agentkit.core.agent.Agent
import com.zulfiqar.agentkit.core.model.AgentMessage
import com.zulfiqar.agentkit.core.model.AgentRole
import com.zulfiqar.agentkit.core.util.IdGenerator
import com.zulfiqar.agentkit.core.util.TimeProvider
import com.zulfiqar.agentkit.ui.compose.state.ChatUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AgentViewModel(
    private val agent: Agent
) : ViewModel() {

    private val _state = MutableStateFlow(ChatUiState())
    val state = _state.asStateFlow()

    fun onInputChange(text: String) {
        _state.update { it.copy(input = text) }
    }

    fun sendMessage() {
        val text = state.value.input
        if (text.isBlank()) return

        val userMessage = AgentMessage(
            id = IdGenerator.newId(),
            role = AgentRole.USER,
            content = text,
            timestamp = TimeProvider.now()
        )

        _state.update {
            it.copy(
                messages = it.messages + userMessage,
                input = "",
                isTyping = true
            )
        }

        viewModelScope.launch {
            try {
                val response = agent.send(text)

                _state.update {
                    it.copy(
                        messages = it.messages + response,
                        isTyping = false
                    )
                }

            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isTyping = false,
                        error = e.message
                    )
                }
            }
        }
    }

    fun clearChat() {
        agent.clear()
        _state.update { ChatUiState() }
    }
}