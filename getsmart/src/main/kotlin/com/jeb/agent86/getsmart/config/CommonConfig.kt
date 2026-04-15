package com.jeb.agent86.getsmart.config

import org.springaicommunity.agent.tools.BraveWebSearchTool
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class CommonConfig {
    @Bean
    fun braveWebSearchTool(
        @Value("\${brave.api.key}") apiKey: String,
        @Value("\${brave.api.resultcount}") resultCount: Int
    ): BraveWebSearchTool {
        return BraveWebSearchTool.builder(apiKey)
            .resultCount(resultCount)
            .build()
    }
}