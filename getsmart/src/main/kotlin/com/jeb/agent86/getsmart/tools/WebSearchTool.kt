package com.jeb.agent86.getsmart.tools

import io.github.oshai.kotlinlogging.KotlinLogging
import io.micrometer.observation.annotation.Observed
import org.springaicommunity.agent.tools.BraveWebSearchTool
import org.springframework.ai.tool.annotation.Tool
import org.springframework.ai.tool.annotation.ToolParam
import org.springframework.stereotype.Component
import dev.langchain4j.agent.tool.Tool as LcTool

const val toolDesc = """Performs Web searches on your behalf. 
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

		Usage notes:
		- If you want to specify particular domains for the search, add the domain(s) to the query string 
            Examples: 
              -- "React Documentation 2025 site:example.com" if you want only references from example.com
              -- "React Documentation 2025 site:example.com site:someothersite.com" if you want only references from example.com or someothersite.com
        - If you get no results back, try one more time, omitting any of the allowed domains or adding more to the query string.
        - Generally, your call to this tool should return at least three results.
		- Web search is only available in the US

		IMPORTANT - Use the correct year in search queries:
		- When searching for recent information, documentation, or current events, always include the current year in your query
		- Example: If searching for latest React docs, search for "React documentation 2025" rather than older years"""

@Component("WebSearchTool")
//@Profile("springai")
open class WebSearchTool(private val braveWebSearchTool: BraveWebSearchTool) {
    private val log = KotlinLogging.logger {}

    @LcTool(toolDesc, name="WebSearch")
    @Observed
    @Tool(name="WebSearch", description = toolDesc)
    open fun webSearch(
        @ToolParam(description = "The search query to use") query: String): String {
        log.info { "Query: $query" }
        return braveWebSearchTool.webSearch(query, null, null)
    }
}
