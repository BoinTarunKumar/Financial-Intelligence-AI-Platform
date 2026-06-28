package com.financeai.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.financeai.dto.DocumentResponse;
import com.financeai.service.DocumentService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.http.MediaType;

import org.springframework.mock.web.MockMultipartFile;

import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(DocumentController.class)
@AutoConfigureMockMvc(addFilters = false)
class DocumentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DocumentService documentService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Should upload document successfully")
    void shouldUploadDocumentSuccessfully() throws Exception {

        MockMultipartFile file =
                new MockMultipartFile(
                        "file",
                        "financial-report.pdf",
                        "application/pdf",
                        "Dummy PDF Content".getBytes()
                );

        when(documentService.uploadDocument(any()))
                .thenReturn("Document uploaded successfully");

        mockMvc.perform(
                        multipart("/api/documents/upload")
                                .file(file)
                                .contentType(MediaType.MULTIPART_FORM_DATA)
                )
                .andExpect(status().isOk())
                .andExpect(content().string("Document uploaded successfully"));

        verify(documentService).uploadDocument(any());
    }

    @Test
    @DisplayName("Should return all uploaded documents")
    void shouldReturnAllDocuments() throws Exception {

        DocumentResponse document1 = DocumentResponse.builder()
                .id(1L)
                .fileName("financial-report.pdf")
                .status("PROCESSED")
                .build();

        DocumentResponse document2 = DocumentResponse.builder()
                .id(2L)
                .fileName("balance-sheet.pdf")
                .status("UPLOADED")
                .build();

        when(documentService.getAllDocuments())
                .thenReturn(List.of(document1, document2));

        mockMvc.perform(get("/api/documents"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].fileName")
                        .value("financial-report.pdf"))
                .andExpect(jsonPath("$[1].fileName")
                        .value("balance-sheet.pdf"));

        verify(documentService).getAllDocuments();
    }

    @Test
    @DisplayName("Should return document by id")
    void shouldReturnDocumentById() throws Exception {

        DocumentResponse response = DocumentResponse.builder()
                .id(1L)
                .fileName("annual-report.pdf")
                .status("PROCESSED")
                .build();

        when(documentService.getDocumentById(1L))
                .thenReturn(response);

        mockMvc.perform(get("/api/documents/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.fileName")
                        .value("annual-report.pdf"));

        verify(documentService).getDocumentById(1L);
    }

    @Test
    @DisplayName("Should delete document successfully")
    void shouldDeleteDocumentSuccessfully() throws Exception {

        doNothing().when(documentService).deleteDocument(anyLong());

        mockMvc.perform(delete("/api/documents/1"))
                .andExpect(status().isNoContent());

        verify(documentService).deleteDocument(1L);
    }

}