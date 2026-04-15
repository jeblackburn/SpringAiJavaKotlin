package com.jeb.agent86.getsmart.config

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.context.properties.bind.ConstructorBinding

@ConfigurationProperties(prefix = "langchain.openai.chat-model")
data class LangChainProperties @ConstructorBinding constructor(
    val modelName: String,
    val apiKey: String,
    val baseUrl: String,
    val logRequests: Boolean,
    val logResponses: Boolean,
)

