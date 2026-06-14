package com.zulfiqar.agentkit.openai.di

import com.zulfiqar.agentkit.core.provider.AgentProvider
import com.zulfiqar.agentkit.openai.api.OpenAIApi
import com.zulfiqar.agentkit.openai.model.OpenAIConfig
import com.zulfiqar.agentkit.openai.provider.OpenAIProvider
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object OpenAINetworkModule {

    fun createProvider(config: OpenAIConfig): AgentProvider {

        val client = OkHttpClient.Builder().build()

        val retrofit = Retrofit.Builder()
            .baseUrl(config.baseUrl)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(OpenAIApi::class.java)

        return OpenAIProvider(
            api = api,
            config = config
        )
    }
}