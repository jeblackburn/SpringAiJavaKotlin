package com.example.demo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springaicommunity.agent.tools.BraveWebSearchTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Agent99Cli implements CommandLineRunner {

    private final ChatClient chatClient;
    private final BraveWebSearchTool bwst;
    private final Logger log = LogManager.getLogger(this.getClass());

    public Agent99Cli(ChatClient chatClient, BraveWebSearchTool bwst) {
        this.chatClient = chatClient;
        this.bwst = bwst;
    }

    @Override
    public void run(String... args) {
        log.info("CLI Running" + chatClient);
        System.out.println(
                chatClient
                        .prompt()
                        .system("Use your existing knowledge to answer questions. If answers require more current data, consult your tools for a solution.")
                        .user("Summarize the final of the 2026 Monte Carlo tennis tournament.")
//                        .tools(bwst)
                        .call()
                        .content()
        );
    }
}

