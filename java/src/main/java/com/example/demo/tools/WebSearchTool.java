package com.example.demo.tools;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springaicommunity.agent.tools.BraveWebSearchTool;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WebSearchTool {

    private final BraveWebSearchTool braveWebSearchTool;
    private final Logger log = LogManager.getLogger(this.getClass().getName());

    public WebSearchTool(BraveWebSearchTool braveWebSearchTool) {
        this.braveWebSearchTool = braveWebSearchTool;
    }

    @Tool(name = "WebSearch", description = """
            Performs Web searches on your behalf.
            - Returns search result information formatted as search result blocks, including links as markdown hyperlinks
            - Use this tool for accessing information available on the web but unknown to you

            CRITICAL REQUIREMENT - You MUST follow this:
            - After answering the user's question, you MUST include a "Sources:" section at the end of your response
            - In the Sources section, list all relevant URLs from the search results as markdown hyperlinks: [Title](URL)
            - This is MANDATORY - never skip including sources in your response
            - Example format:

                [Your answer here]

                Sources:
                - [Source Title 1](https://example.com/1)
                - [Source Title 2](https://example.com/2)

            parameters:
                - query: The search query
                - allowedDomains: A list of strings representing the domains that can return results. Other domains will not be included.
                - blockedDomains: A list of strings representing domains explicitly to exclude.

            Usage notes:
            - Domain filtering is supported to include or block specific websites (applied client-side after fetching results)
            - Strongly consider using search operators in your query (e.g., "Spring AI site:spring.io")
            - Web search is only available in the US

            IMPORTANT - Use the correct year in search queries:
            - When searching for recent information, documentation, or current events, always include the current year in your query
            - Example: If searching for latest React docs, search for "React documentation 2025" rather than older years""")
    public String webSearch(
            @ToolParam(description = "The search query to use") String query,
            @ToolParam(description = "Only include search results from these domains", required = false) List<String> allowedDomains,
            @ToolParam(description = "Never include search results from these domains", required = false) List<String> blockedDomains) {
        log.info("query = " + query);
        return braveWebSearchTool.webSearch(query, allowedDomains, blockedDomains);
    }
}

