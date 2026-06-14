package com.zulfiqar.agentkit.ui.compose.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.zulfiqar.agentkit.ui.compose.component.MessageInput
import com.zulfiqar.agentkit.ui.compose.component.MessageList
import com.zulfiqar.agentkit.ui.compose.component.TopBar
import com.zulfiqar.agentkit.ui.compose.viewmodel.AgentViewModel

@Composable
fun AgentScreen(viewModel: AgentViewModel) {
    val state by viewModel.state.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        topBar = { TopBar(onClear = viewModel::clearChat) },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        contentWindowInsets = androidx.compose.foundation.layout.WindowInsets(
            left = 0.dp,
            top = 0.dp,
            right = 0.dp,
            bottom = 0.dp
        )
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            MessageList(
                messages = state.messages,
                isTyping = state.isTyping,
                modifier = Modifier.fillMaxSize()
            )
            MessageInput(
                text = state.input,
                onTextChange = viewModel::onInputChange,
                onSend = viewModel::sendMessage,
                modifier = Modifier
                    .align(androidx.compose.ui.Alignment.BottomCenter)
                    .padding(12.dp)
            )
        }
    }
}