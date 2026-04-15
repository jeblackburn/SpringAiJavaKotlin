package com.jeb.agent99.config

import com.jeb.agent99.tools.ActiveTools
import com.jeb.agent99.tools.WebSearchTool
import org.springaicommunity.agent.tools.BraveWebSearchTool
import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.ollama.OllamaChatModel
import org.springframework.ai.openai.OpenAiChatModel
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Profile


@Configuration
class Agent99Configuration {

    @Bean
    @Profile("ollama")
    fun ollamaChatClient(ollamaChatModel: OllamaChatModel, tools: ActiveTools, wst: WebSearchTool, bwst: BraveWebSearchTool): ChatClient =
        ChatClient.builder(ollamaChatModel)
            .defaultTools(wst)
            .build()

    @Bean
    @Profile("openai")
    fun openAiChatClient(openAiChatModel: OpenAiChatModel, tools: ActiveTools): ChatClient =
        ChatClient.builder(openAiChatModel)
//            .defaultTools(tools.getTools())
            .build()

    @Bean
    fun braveWebSearchTool(
        @Value("\${brave.api.key}") apiKey: String,
        @Value("\${brave.api.resultcount}") resultCount: Int
        ): BraveWebSearchTool {
        return BraveWebSearchTool.builder(apiKey)
            .resultCount(resultCount)
            .build()
    }

    @Bean
    fun defaultTools(webSearchTool: WebSearchTool): ActiveTools {
        val tools = ActiveTools()
        tools.addTool(webSearchTool)
        return tools
    }
}