package com.jeb.agent86.getsmart.langchain

import dev.langchain4j.service.spring.AiService
import dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT

@AiService(
    wiringMode = EXPLICIT,
    chatModel = "LcOpenAiChatClient",
    tools=["WebSearchTool"])
interface OpenAiLangchainAssistant {
    fun chat(prompt: String): String
}

@AiService(wiringMode = EXPLICIT, chatModel = "LcOllamaChatClient", tools=["WebSearchTool"])
interface OllammaAssistant {
    fun chat(prompt: String): String
}