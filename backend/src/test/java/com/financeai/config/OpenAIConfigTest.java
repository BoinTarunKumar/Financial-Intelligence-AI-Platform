package com.financeai.config;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class OpenAIConfigTest {

    @Autowired(required = false)
    private ChatClient chatClient;

    @Autowired(required = false)
    private EmbeddingModel embeddingModel;

    @Test
    void shouldLoadChatClientBean() {
        assertNotNull(chatClient);
    }

    @Test
    void shouldLoadEmbeddingModelBean() {
        assertNotNull(embeddingModel);
    }

}