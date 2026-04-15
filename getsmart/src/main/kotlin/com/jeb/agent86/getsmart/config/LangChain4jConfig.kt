package com.jeb.agent86.getsmart.config

import dev.langchain4j.model.chat.ChatModel
import dev.langchain4j.model.ollama.OllamaChatModel
import dev.langchain4j.model.openai.OpenAiChatModel
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Profile


@Configuration
@Profile("langchain")
@EnableConfigurationProperties(LangChainProperties::class)
class LangChain4jConfig() {

    @Bean("LcOpenAiChatClient")
    fun openaiChatClient(langChainProperties: LangChainProperties): ChatModel {
        return OpenAiChatModel.builder()
            .modelName(langChainProperties.modelName)
            .apiKey(langChainProperties.apiKey)
            .baseUrl(langChainProperties.baseUrl)
            .customHeaders { mapOf(Pair("api-key", langChainProperties.apiKey)) }
            .logRequests(langChainProperties.logRequests)
            .logResponses(langChainProperties.logResponses)
            .build()
    }

    @Bean("LcOllamaChatClient")
    fun ollamaChatClient(
    @Value("\${langchain.ollama.chat-model.model-name}") modelName: String,
    @Value("\${langchain.ollama.chat-model.base-url}") baseUrl: String): ChatModel {
        return OllamaChatModel.builder()
            .modelName(modelName)
            .baseUrl(baseUrl)
            .build()
    }

}
