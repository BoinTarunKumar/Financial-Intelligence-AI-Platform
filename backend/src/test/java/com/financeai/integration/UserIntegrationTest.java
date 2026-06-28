package com.financeai.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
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

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class UserIntegrationTest {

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
                .email("integrationuser@gmail.com")
                .password("Password@123")
                .build();

        mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(registerRequest)));

        LoginRequest loginRequest = LoginRequest.builder()
                .email("integrationuser@gmail.com")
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
    @DisplayName("Should get all users")
    void shouldGetAllUsers() throws Exception {

        mockMvc.perform(get("/api/users")
                        .header(HttpHeaders.AUTHORIZATION,
                                "Bearer " + jwtToken))

                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON
                ));
    }

    @Test
    @DisplayName("Should get user by id")
    void shouldGetUserById() throws Exception {

        mockMvc.perform(get("/api/users/1")
                        .header(HttpHeaders.AUTHORIZATION,
                                "Bearer " + jwtToken))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.email").exists());
    }

    @Test
    @DisplayName("Should delete user")
    void shouldDeleteUser() throws Exception {

        mockMvc.perform(delete("/api/users/1")
                        .header(HttpHeaders.AUTHORIZATION,
                                "Bearer " + jwtToken))

                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("Should reject request without JWT")
    void shouldRejectWithoutJwt() throws Exception {

        mockMvc.perform(get("/api/users"))

                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("Should reject invalid JWT")
    void shouldRejectInvalidJwt() throws Exception {

        mockMvc.perform(get("/api/users")
                        .header(HttpHeaders.AUTHORIZATION,
                                "Bearer invalid-token"))

                .andExpect(status().isUnauthorized());
    }

}