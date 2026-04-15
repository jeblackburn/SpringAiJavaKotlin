package com.jeb.agent86.getsmart

import com.jeb.agent86.getsmart.langchain.OllammaAssistant
import com.jeb.agent86.getsmart.langchain.OpenAiLangchainAssistant
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Component

@Component
@Profile("langchain")
class GetSmartLangChainCli(private val lcAssistant: OpenAiLangchainAssistant, private val olAssistant: OllammaAssistant): CommandLineRunner {
    override fun run(vararg args: String?) {
//        println(chatModel.chat("Explain scoring in tennis."))
        val prompt = "Summarize the final match of the 2026 Monte Carlo tennis tournament."
        println("***************** OPENAI ******************")
        println(lcAssistant.chat(prompt))
        println("***************** Gemma4 E4B ******************")
        println(olAssistant.chat(prompt))
    }
}