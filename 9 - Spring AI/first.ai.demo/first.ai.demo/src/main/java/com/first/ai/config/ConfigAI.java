
package com.first.ai.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.EventFilter;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigAI {

    @Bean
    public ChatClient chatClient(
            ChatClient.Builder builder,
            SessionService sessionService) {

        return builder

                // Configure session-based conversation memory
                .defaultAdvisors(
                        SessionAdvisors.builder(sessionService)

                                // Retrieve the latest 20 events
                                // while preserving complete turns
                                .memory(memory ->
                                        memory.eventFilter(
                                                EventFilter.lastN(20)
                                        )
                                )

                                .build()
                )

                // Build the final ChatClient
                .build();
    }
}
