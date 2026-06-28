package com.financeai.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.financeai.dto.ChatRequest;
import com.financeai.dto.ChatResponse;
import com.financeai.service.ChatService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ChatController.class)
@AutoConfigureMockMvc(addFilters = false)
class ChatControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ChatService chatService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Should return AI response successfully")
    void shouldReturnAIResponseSuccessfully() throws Exception {

        ChatRequest request = ChatRequest.builder()
                .question("What is the company's net profit?")
                .build();

        ChatResponse response = ChatResponse.builder()
                .answer("The company's net profit is ₹24.5 Crores.")
                .build();

        when(chatService.askQuestion(any(ChatRequest.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/chat/ask")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.answer")
                        .value("The company's net profit is ₹24.5 Crores."));

        verify(chatService).askQuestion(any(ChatRequest.class));
    }

    @Test
    @DisplayName("Should return validation error for empty question")
    void shouldReturnValidationError() throws Exception {

        ChatRequest request = ChatRequest.builder()
                .question("")
                .build();

        mockMvc.perform(post("/api/chat/ask")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isBadRequest());
    }

}