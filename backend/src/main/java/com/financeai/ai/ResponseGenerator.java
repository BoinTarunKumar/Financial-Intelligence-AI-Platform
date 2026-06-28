package com.financeai.ai;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ResponseGenerator {

    private final ChatClient chatClient;

    /**
     * Generate AI response using prepared RAG prompt.
     */
    @SuppressWarnings("null")
    public String generateResponse(String prompt) {

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();

    }

}