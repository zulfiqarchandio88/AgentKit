package com.zulfiqar.agentkit.sample

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.zulfiqar.agentkit.core.agent.Agent
import com.zulfiqar.agentkit.core.agent.AgentConfig
import com.zulfiqar.agentkit.gemini.di.GeminiNetworkModule
import com.zulfiqar.agentkit.gemini.model.GeminiConfig
import com.zulfiqar.agentkit.openai.di.OpenAINetworkModule
import com.zulfiqar.agentkit.openai.model.OpenAIConfig
import com.zulfiqar.agentkit.ui.compose.screen.AgentScreen
import com.zulfiqar.agentkit.ui.compose.viewmodel.AgentViewModel

// 👇 Uncomment this when you want Gemini
// import com.zulfiqar.agentkit.gemini.di.GeminiNetworkModule
// import com.zulfiqar.agentkit.gemini.model.GeminiConfig

@Composable
fun ChatDemoScreen(
    modifier: Modifier = Modifier
) {

    Box(modifier = modifier.fillMaxSize()) {

        /**
         * =========================
         * PROVIDER SELECTION
         * =========================
         */

        // 🔥 OPENAI PROVIDER (ACTIVE)
        val provider = remember {
            OpenAINetworkModule.createProvider(
                OpenAIConfig(
                    apiKey = "YOUR_OPENAI_API_KEY",
                    model = "gpt-4o-mini"
                )
            )
        }


        // 🤖 GEMINI PROVIDER (UNCOMMENT TO USE)

//        val provider = remember {
//            GeminiNetworkModule.createProvider(
//                GeminiConfig(
//                    apiKey = "YOUR_GEMINI_API_KEY",
//                    model = "gemini-1.5-pro"
//                )
//            )
//        }


        /**
         * =========================
         * AGENT CREATION
         * =========================
         */

        val agent = remember {
            Agent(
                provider = provider,
                config = AgentConfig(
                    systemPrompt = "You are a helpful assistant"
                )
            )
        }

        /**
         * =========================
         * VIEWMODEL
         * =========================
         */

        val viewModel = remember {
            AgentViewModel(agent)
        }

        /**
         * =========================
         * UI
         * =========================
         */

        AgentScreen(viewModel = viewModel)
    }
}