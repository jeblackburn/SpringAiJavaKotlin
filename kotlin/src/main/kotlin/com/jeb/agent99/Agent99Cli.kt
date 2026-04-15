package com.jeb.agent99

import com.jeb.agent99.tools.WebSearchTool
import io.github.oshai.kotlinlogging.KotlinLogging
import org.springaicommunity.agent.tools.BraveWebSearchTool
import org.springframework.ai.chat.client.ChatClient
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.stereotype.Component

@Component
class Agent99Cli(val chatClient: ChatClient, val wst: WebSearchTool, val bwst: BraveWebSearchTool) : CommandLineRunner {
    private val log = KotlinLogging.logger {}

    override fun run(vararg args: String) {
        log.info{"CLI Running $chatClient"}
        println(
            chatClient
                .prompt()
                .system("Use your existing knowledge to answer questions. If answers require more current data, consult your tools for a solution.")
                .user("Summarize the final of the 2026 Monte Carlo tennis tournament.")
//                .tools(WebSearchTool(bwst))
                .call()
                .content()
        )
    }
}