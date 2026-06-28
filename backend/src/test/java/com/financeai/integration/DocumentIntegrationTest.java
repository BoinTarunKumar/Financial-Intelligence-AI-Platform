package com.financeai.integration;

import com.fasterxml.jackson.databind.JsonNode;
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

import org.springframework.mock.web.MockMultipartFile;

import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class DocumentIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private String jwtToken;

    private Long documentId;

    @BeforeEach
    void setUp() throws Exception {

        RegisterRequest registerRequest = RegisterRequest.builder()
                .firstName("Tarun")
                .lastName("Kumar")
                .email("documentuser@gmail.com")
                .password("Password@123")
                .build();

        mockMvc.perform(post("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(registerRequest)));

        LoginRequest loginRequest = LoginRequest.builder()
                .email("documentuser@gmail.com")
                .password("Password@123")
                .build();

        String loginResponse = mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(loginRequest)))
                .andReturn()
                .getResponse()
                .getContentAsString();

        jwtToken = objectMapper.readTree(loginResponse)
                .get("accessToken")
                .asText();

        MockMultipartFile file =
                new MockMultipartFile(
                        "file",
                        "financial-report.pdf",
                        "application/pdf",
                        "Dummy Financial Report".getBytes()
                );

        String uploadResponse = mockMvc.perform(
                        multipart("/api/documents/upload")
                                .file(file)
                                .header(HttpHeaders.AUTHORIZATION,
                                        "Bearer " + jwtToken))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        JsonNode node = objectMapper.readTree(uploadResponse);

        if (node.has("id")) {
            documentId = node.get("id").asLong();
        }
    }

    @Test
    @DisplayName("Should upload document successfully")
    void shouldUploadDocumentSuccessfully() throws Exception {

        MockMultipartFile file =
                new MockMultipartFile(
                        "file",
                        "balance-sheet.pdf",
                        "application/pdf",
                        "Balance Sheet".getBytes()
                );

        mockMvc.perform(
                        multipart("/api/documents/upload")
                                .file(file)
                                .header(HttpHeaders.AUTHORIZATION,
                                        "Bearer " + jwtToken))
                .andExpect(status().isCreated());
    }

    @Test
    @DisplayName("Should get all documents")
    void shouldGetAllDocuments() throws Exception {

        mockMvc.perform(get("/api/documents")
                        .header(HttpHeaders.AUTHORIZATION,
                                "Bearer " + jwtToken))
                .andExpect(status().isOk())
                .andExpect(content()
                        .contentTypeCompatibleWith(
                                MediaType.APPLICATION_JSON
                        ));
    }

    @Test
    @DisplayName("Should get document by id")
    void shouldGetDocumentById() throws Exception {

        if (documentId != null) {

            mockMvc.perform(get("/api/documents/{id}", documentId)
                            .header(HttpHeaders.AUTHORIZATION,
                                    "Bearer " + jwtToken))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id").value(documentId));
        }
    }

    @Test
    @DisplayName("Should delete document")
    void shouldDeleteDocument() throws Exception {

        if (documentId != null) {

            mockMvc.perform(delete("/api/documents/{id}", documentId)
                            .header(HttpHeaders.AUTHORIZATION,
                                    "Bearer " + jwtToken))
                    .andExpect(status().isNoContent());
        }
    }

    @Test
    @DisplayName("Should reject upload without JWT")
    void shouldRejectUploadWithoutJwt() throws Exception {

        MockMultipartFile file =
                new MockMultipartFile(
                        "file",
                        "financial-report.pdf",
                        "application/pdf",
                        "Report".getBytes()
                );

        mockMvc.perform(
                        multipart("/api/documents/upload")
                                .file(file))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("Should reject invalid JWT")
    void shouldRejectInvalidJwt() throws Exception {

        mockMvc.perform(get("/api/documents")
                        .header(HttpHeaders.AUTHORIZATION,
                                "Bearer invalid-token"))
                .andExpect(status().isUnauthorized());
    }

}