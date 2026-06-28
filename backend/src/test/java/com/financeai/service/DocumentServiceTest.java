package com.financeai.service;

import com.financeai.entity.Document;
import com.financeai.repository.DocumentRepository;
import com.financeai.kafka.DocumentUploadProducer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.mock.web.MockMultipartFile;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DocumentServiceTest {

    @Mock
    private DocumentRepository documentRepository;

    @Mock
    private DocumentUploadProducer documentUploadProducer;

    @InjectMocks
    private DocumentService documentService;

    private Document document;

    @BeforeEach
    void setUp() {

        document = Document.builder()
                .id(1L)
                .fileName("financial-report.pdf")
                .originalFileName("financial-report.pdf")
                .contentType("application/pdf")
                .fileSize(1024L)
                .status("UPLOADED")
                .build();
    }

    @Test
    @DisplayName("Should save uploaded document")
    void shouldUploadDocumentSuccessfully() {

        MockMultipartFile file =
                new MockMultipartFile(
                        "file",
                        "financial-report.pdf",
                        "application/pdf",
                        "Dummy Content".getBytes()
                );

        when(documentRepository.save(any(Document.class)))
                .thenReturn(document);

        String response = documentService.uploadDocument(file);

        assertEquals(
                "Document uploaded successfully",
                response
        );

        verify(documentRepository).save(any(Document.class));

        verify(documentUploadProducer)
                .publishDocumentUploadEvent(any());
    }

    @Test
    @DisplayName("Should return all documents")
    void shouldReturnAllDocuments() {

        when(documentRepository.findAll())
                .thenReturn(List.of(document));

        List<Document> documents =
                documentService.getAllDocuments();

        assertEquals(1, documents.size());

        assertEquals(
                "financial-report.pdf",
                documents.get(0).getFileName()
        );
    }

    @Test
    @DisplayName("Should return document by id")
    void shouldReturnDocumentById() {

        when(documentRepository.findById(1L))
                .thenReturn(Optional.of(document));

        Document result =
                documentService.getDocumentById(1L);

        assertNotNull(result);

        assertEquals(
                "financial-report.pdf",
                result.getFileName()
        );
    }

    @Test
    @DisplayName("Should throw exception when document not found")
    void shouldThrowExceptionWhenDocumentNotFound() {

        when(documentRepository.findById(10L))
                .thenReturn(Optional.empty());

        assertThrows(
                RuntimeException.class,
                () -> documentService.getDocumentById(10L)
        );
    }

    @Test
    @DisplayName("Should delete document successfully")
    void shouldDeleteDocumentSuccessfully() {

        when(documentRepository.existsById(1L))
                .thenReturn(true);

        doNothing().when(documentRepository)
                .deleteById(1L);

        documentService.deleteDocument(1L);

        verify(documentRepository)
                .deleteById(1L);
    }

}