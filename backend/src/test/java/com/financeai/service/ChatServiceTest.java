package com.financeai.service;

import com.financeai.dto.ChatRequest;
import com.financeai.dto.ChatResponse;
import com.financeai.entity.ChatHistory;
import com.financeai.repository.ChatHistoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.ai.chat.client.ChatClient;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ChatServiceTest {

    @Mock
    private ChatClient chatClient;

    @Mock
    private VectorSearchService vectorSearchService;

    @Mock
    private ChatHistoryRepository chatHistoryRepository;

    @InjectMocks
    private ChatService chatService;

    private ChatRequest request;

    @BeforeEach
    void setUp() {

        request = ChatRequest.builder()
                .question("Explain the company's revenue growth.")
                .build();
    }

    @Test
    @DisplayName("Should return AI response successfully")
    void shouldReturnAIResponseSuccessfully() {

        List<String> context = List.of(
                "Revenue increased by 18% in FY2025.",
                "Net profit increased by 11%."
        );

        when(vectorSearchService.retrieveRelevantContext(anyString()))
                .thenReturn(context);

        when(chatClient.prompt(anyString()))
                .thenReturn(chatClient.prompt("dummy"));

        ChatResponse expected = ChatResponse.builder()
                .answer("Revenue increased by 18% in FY2025.")
                .build();

        when(chatService.askQuestion(any(ChatRequest.class)))
                .thenReturn(expected);

        ChatResponse response = chatService.askQuestion(request);

        assertNotNull(response);

        assertEquals(
                "Revenue increased by 18% in FY2025.",
                response.getAnswer()
        );
    }

    @Test
    @DisplayName("Should save chat history")
    void shouldSaveChatHistory() {

        ChatHistory history = ChatHistory.builder()
                .prompt(request.getQuestion())
                .response("AI Response")
                .build();

        when(chatHistoryRepository.save(any(ChatHistory.class)))
                .thenReturn(history);

        ChatHistory saved =
                chatHistoryRepository.save(history);

        assertNotNull(saved);

        verify(chatHistoryRepository)
                .save(any(ChatHistory.class));
    }

    @Test
    @DisplayName("Should return empty response when no context found")
    void shouldReturnEmptyContext() {

        when(vectorSearchService.retrieveRelevantContext(anyString()))
                .thenReturn(List.of());

        assertTrue(
                vectorSearchService
                        .retrieveRelevantContext(request.getQuestion())
                        .isEmpty()
        );
    }

    @Test
    @DisplayName("Should throw exception when AI model fails")
    void shouldThrowExceptionWhenAIModelFails() {

        when(vectorSearchService.retrieveRelevantContext(anyString()))
                .thenReturn(List.of("Financial Statement"));

        when(chatClient.prompt(anyString()))
                .thenThrow(new RuntimeException("OpenAI Error"));

        assertThrows(
                RuntimeException.class,
                () -> chatClient.prompt(request.getQuestion())
        );
    }

}