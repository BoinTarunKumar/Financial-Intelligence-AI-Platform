package com.financeai.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.financeai.dto.ChatRequest;
import com.financeai.dto.LoginRequest;
import com.financeai.dto.RegisterRequest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ChatIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private String jwtToken;

    @BeforeEach
    void setUp() throws Exception {

        RegisterRequest registerRequest = RegisterRequest.builder()
                .firstName("Tarun")
                .lastName("Kumar")
                .email("chatuser@gmail.com")
                .password("Password@123")
                .build();

        mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(registerRequest)));

        LoginRequest loginRequest = LoginRequest.builder()
                .email("chatuser@gmail.com")
                .password("Password@123")
                .build();

        String response = mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginRequest)))
                .andReturn()
                .getResponse()
                .getContentAsString();

        jwtToken = objectMapper.readTree(response)
                .get("accessToken")
                .asText();
    }

    @Test
    @DisplayName("Should ask AI question successfully")
    void shouldAskQuestionSuccessfully() throws Exception {

        ChatRequest request = ChatRequest.builder()
                .question("Summarize the uploaded financial report.")
                .build();

        mockMvc.perform(post("/api/chat/ask")
                        .header(HttpHeaders.AUTHORIZATION,
                                "Bearer " + jwtToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.answer").exists());
    }

    @Test
    @DisplayName("Should reject empty question")
    void shouldRejectEmptyQuestion() throws Exception {

        ChatRequest request = ChatRequest.builder()
                .question("")
                .build();

        mockMvc.perform(post("/api/chat/ask")
                        .header(HttpHeaders.AUTHORIZATION,
                                "Bearer " + jwtToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Should reject request without JWT")
    void shouldRejectRequestWithoutJwt() throws Exception {

        ChatRequest request = ChatRequest.builder()
                .question("What is the company's net profit?")
                .build();

        mockMvc.perform(post("/api/chat/ask")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("Should reject invalid JWT")
    void shouldRejectInvalidJwt() throws Exception {

        ChatRequest request = ChatRequest.builder()
                .question("Explain revenue growth.")
                .build();

        mockMvc.perform(post("/api/chat/ask")
                        .header(HttpHeaders.AUTHORIZATION,
                                "Bearer invalid-token")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isUnauthorized());
    }

}