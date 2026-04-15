package com.jeb.agent86.getsmart

import com.jeb.agent86.getsmart.tools.WebSearchTool
import org.springframework.ai.chat.client.ChatClient
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Component


@Component
@Profile("springai")
class GetSmartSpringAiCli(private val chatClient: ChatClient, private val wst: WebSearchTool) : CommandLineRunner {

    override fun run(vararg args: String) {
        println(
            chatClient
                .prompt()
                .tools(wst)
                .system("""
                    Use your existing knowledge to answer questions. 
                    If answers require more current data, YOU MUST use available tools for a solution.
                    """.trimIndent())
                .user("Summarize the final of the 2026 Monte Carlo tennis tournament.")
                .call()
                .content()
        )
    }
}