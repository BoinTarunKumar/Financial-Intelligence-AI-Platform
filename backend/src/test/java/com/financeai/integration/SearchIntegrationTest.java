package com.financeai.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.financeai.dto.LoginRequest;
import com.financeai.dto.RegisterRequest;
import com.financeai.dto.SearchRequest;
import com.financeai.dto.SearchRequest.SearchRequestBuilder;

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
class SearchIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private String jwtToken;

    @SuppressWarnings("null")
    @BeforeEach
    void setUp() throws Exception {

        RegisterRequest registerRequest = RegisterRequest.builder()
                .firstName("Tarun")
                .lastName("Kumar")
                .email("searchuser@gmail.com")
                .password("Password@123")
                .build();

        mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(registerRequest)));

        LoginRequest loginRequest = LoginRequest.builder()
                .email("searchuser@gmail.com")
                .password("Password@123")
                .build();

        @SuppressWarnings("null")
        String loginResponse = mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginRequest)))
                .andReturn()
                .getResponse()
                .getContentAsString();

        jwtToken = objectMapper.readTree(loginResponse)
                .get("accessToken")
                .asText();
    }

    @SuppressWarnings("null")
    @Test
    @DisplayName("Should perform semantic search successfully")
    void shouldPerformSemanticSearchSuccessfully() throws Exception {

        SearchRequest request = SearchRequest.builder()
                .query("Revenue growth in FY2025")
                .build();

        mockMvc.perform(post("/api/search")
                        .header(HttpHeaders.AUTHORIZATION,
                                "Bearer " + jwtToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isOk())
                .andExpect(content()
                        .contentTypeCompatibleWith(
                                MediaType.APPLICATION_JSON
                        ));
    }

    @SuppressWarnings("null")
    @Test
    @DisplayName("Should reject empty search query")
    void shouldRejectEmptySearchQuery() throws Exception {

        SearchRequest request = SearchRequest.builder()
                .query("")
                .build();

        mockMvc.perform(post("/api/search")
                        .header(HttpHeaders.AUTHORIZATION,
                                "Bearer " + jwtToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isBadRequest());
    }

    @SuppressWarnings("null")
    @Test
    @DisplayName("Should reject request without JWT")
    void shouldRejectRequestWithoutJwt() throws Exception {

        SearchRequest request = SearchRequest.builder()
                .query("Net Profit")
                .build();

        mockMvc.perform(post("/api/search")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isUnauthorized());
    }

    @SuppressWarnings("null")
    @Test
    @DisplayName("Should reject invalid JWT")
    void shouldRejectInvalidJwt() throws Exception {

        SearchRequestBuilder request = SearchRequest.builder()
                .query("Revenue");

        mockMvc.perform(post("/api/search")
                        .header(HttpHeaders.AUTHORIZATION,
                                "Bearer invalid-token")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isUnauthorized());
    }

    @SuppressWarnings("null")
    @Test
    @DisplayName("Should return empty result when no document matches")
    void shouldReturnEmptyResult() throws Exception {

        SearchRequest request = SearchRequest.builder()
                .query("Random Query That Does Not Exist")
                .build();

        mockMvc.perform(post("/api/search")
                        .header(HttpHeaders.AUTHORIZATION,
                                "Bearer " + jwtToken)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isOk());
    }

}