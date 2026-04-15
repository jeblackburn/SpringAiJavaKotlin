package com.jeb.agent86.getsmart.config

import com.jeb.agent86.getsmart.tools.WebSearchTool
import org.springaicommunity.agent.tools.BraveWebSearchTool
import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor
import org.springframework.ai.ollama.OllamaChatModel
import org.springframework.ai.openai.OpenAiChatModel
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Profile

@Configuration
@Profile("springai")
class GetSmartAppConfig {
    @Bean
    @Profile("ollama")
    fun ollamaChatClient(ollamaChatModel: OllamaChatModel, wst: WebSearchTool): ChatClient =
        ChatClient.builder(ollamaChatModel)
            .defaultAdvisors { SimpleLoggerAdvisor() }
//            .defaultTools(wst)
            .build()

    @Bean
    @Profile("openai")
    fun openAiChatClient(openAiChatModel: OpenAiChatModel, wst: WebSearchTool): ChatClient =
        ChatClient.builder(openAiChatModel)
            .defaultAdvisors { SimpleLoggerAdvisor() }
            .defaultTools(wst)
            .build()

}