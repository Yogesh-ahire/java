
package com.first.ai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AIController {

    private final ChatClient chatClient;

    public AIController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    // Chat endpoint
    @PostMapping("/ask")
    public String ask(@RequestBody ChatRequest request) {

        return chatClient

                // Start a new prompt
                .prompt()

                // Send the user's message
                .user(request.prompt())

                // Associate this request with its conversation
                .advisors(
                        SessionAdvisors.session(
                                request.conversationId()
                        )
                )

                // Execute the model request
                .call()

                // Extract the AI response
                .content();
    }

    // Testing endpoint
    @GetMapping("/test")
    public String test() {
        return "Spring AI application is working!";
    }

    // Request body
    public record ChatRequest(
            String prompt,
            String conversationId
    ) {
    }
}
