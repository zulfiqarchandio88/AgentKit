package com.zulfiqar.agentkit.gemini.mapper

import com.zulfiqar.agentkit.gemini.api.GeminiResponse

object GeminiMapper {

    fun extractText(response: GeminiResponse): String {
        return response.candidates
            .firstOrNull()
            ?.content
            ?.parts
            ?.firstOrNull()
            ?.text
            ?: ""
    }
}