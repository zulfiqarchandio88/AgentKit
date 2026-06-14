package com.zulfiqar.agentkit.gemini.di

import com.zulfiqar.agentkit.gemini.api.GeminiApi
import com.zulfiqar.agentkit.gemini.model.GeminiConfig
import com.zulfiqar.agentkit.gemini.provider.GeminiProvider

object GeminiNetworkModule {

    fun createProvider(config: GeminiConfig): GeminiProvider {

        val retrofit = retrofit2.Retrofit.Builder()
            .baseUrl(config.baseUrl)
            .addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create())
            .build()

        val api = retrofit.create(GeminiApi::class.java)

        return GeminiProvider(api, config)
    }
}