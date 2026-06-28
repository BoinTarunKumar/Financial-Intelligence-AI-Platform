package com.financeai.ai;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OpenAIClient {

    private final ChatClient chatClient;

    /**
     * Generates an AI response from the given prompt.
     *
     * @param prompt User prompt
     * @return AI generated response
     */
    @SuppressWarnings("null")
    public String generateResponse(String prompt) {

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();

    }

}