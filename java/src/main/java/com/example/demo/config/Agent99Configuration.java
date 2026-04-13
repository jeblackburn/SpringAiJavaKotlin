package com.example.demo.config;


import com.example.demo.tools.ActiveTools;
import com.example.demo.tools.WebSearchTool;
import org.springaicommunity.agent.tools.BraveWebSearchTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class Agent99Configuration {

    @Bean
    @Profile("ollama")
    public ChatClient ollamaChatClient(OllamaChatModel ollamaChatModel, ActiveTools tools, BraveWebSearchTool bwst, WebSearchTool wst) {
        return ChatClient.builder(ollamaChatModel)
                .defaultTools(tools.getTools().toArray())
                .build();
    }

    @Bean
    @Profile("grove")
    public ChatClient openAiChatClient(OpenAiChatModel openAiChatModel, ActiveTools tools, BraveWebSearchTool bwst) {
        return ChatClient.builder(openAiChatModel)
//                .defaultTools(new WebSearchTool(bwst))
                .build();
    }

    @Bean
    public BraveWebSearchTool braveWebSearchTool(
            @Value("${brave.api.key}") String apiKey,
            @Value("${brave.api.resultcount}") int resultCount) {
        return BraveWebSearchTool.builder(apiKey)
                .resultCount(resultCount)
                .build();
    }

    @Bean
    public ActiveTools defaultTools(WebSearchTool webSearchTool) {
//    public ActiveTools defaultTools() {
        ActiveTools tools = new ActiveTools();
        tools.addTool(webSearchTool);
        return tools;
    }
}

