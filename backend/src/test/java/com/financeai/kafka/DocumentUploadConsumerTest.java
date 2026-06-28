package com.financeai.kafka;

import com.financeai.dto.DocumentUploadEvent;
import com.financeai.service.DocumentProcessingService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DocumentUploadConsumerTest {

    @Mock
    private DocumentProcessingService documentProcessingService;

    @InjectMocks
    private DocumentUploadConsumer documentUploadConsumer;

    private DocumentUploadEvent event;

    @BeforeEach
    void setUp() {

        event = DocumentUploadEvent.builder()
                .documentId(1L)
                .fileName("financial-report.pdf")
                .uploadedBy("tarun@gmail.com")
                .build();
    }

    @Test
    @DisplayName("Should consume document upload event")
    void shouldConsumeDocumentUploadEvent() {

        doNothing().when(documentProcessingService)
                .processDocument(event);

        documentUploadConsumer.consume(event);

        verify(documentProcessingService, times(1))
                .processDocument(event);
    }

    @Test
    @DisplayName("Should process multiple document upload events")
    void shouldProcessMultipleDocumentUploadEvents() {

        doNothing().when(documentProcessingService)
                .processDocument(any(DocumentUploadEvent.class));

        documentUploadConsumer.consume(event);
        documentUploadConsumer.consume(event);

        verify(documentProcessingService, times(2))
                .processDocument(any(DocumentUploadEvent.class));
    }

    @Test
    @DisplayName("Should propagate processing exception")
    void shouldHandleProcessingException() {

        doThrow(new RuntimeException("Processing failed"))
                .when(documentProcessingService)
                .processDocument(event);

        RuntimeException exception = org.junit.jupiter.api.Assertions.assertThrows(
                RuntimeException.class,
                () -> documentUploadConsumer.consume(event)
        );

        org.junit.jupiter.api.Assertions.assertEquals(
                "Processing failed",
                exception.getMessage()
        );

        verify(documentProcessingService)
                .processDocument(event);
    }

}