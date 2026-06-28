package com.financeai.kafka;

import com.financeai.dto.DocumentUploadEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.kafka.core.KafkaTemplate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DocumentUploadProducerTest {

    @Mock
    private KafkaTemplate<String, DocumentUploadEvent> kafkaTemplate;

    @InjectMocks
    private DocumentUploadProducer producer;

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
    @DisplayName("Should publish document upload event")
    void shouldPublishDocumentUploadEvent() {

        producer.publishDocumentUploadEvent(event);

        verify(kafkaTemplate, times(1))
                .send(
                        eq("document-upload-topic"),
                        any(DocumentUploadEvent.class)
                );
    }

    @Test
    @DisplayName("Should publish correct event payload")
    void shouldPublishCorrectEventPayload() {

        producer.publishDocumentUploadEvent(event);

        verify(kafkaTemplate).send(
                "document-upload-topic",
                event
        );
    }

    @Test
    @DisplayName("Should publish multiple document upload events")
    void shouldPublishMultipleEvents() {

        producer.publishDocumentUploadEvent(event);
        producer.publishDocumentUploadEvent(event);

        verify(kafkaTemplate, times(2))
                .send(
                        eq("document-upload-topic"),
                        any(DocumentUploadEvent.class)
                );
    }

}