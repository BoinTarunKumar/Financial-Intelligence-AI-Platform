package com.financeai.kafka;

import com.financeai.dto.DocumentUploadEvent;
import com.financeai.service.EmbeddingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class DocumentEmbeddingConsumer {

    private final EmbeddingService embeddingService;

    /**
     * Consumes document upload events and triggers the
     * document embedding pipeline.
     */
    @KafkaListener(
            topics = "document-upload-topic",
            groupId = "embedding-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(
            DocumentUploadEvent event,
            @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
            @Header(KafkaHeaders.OFFSET) long offset,
            @Header(KafkaHeaders.RECEIVED_PARTITION) int partition) {

        log.info(
                "Received document upload event. Topic={}, Partition={}, Offset={}, DocumentId={}",
                topic,
                partition,
                offset,
                event.getDocumentId()
        );

        try {

            embeddingService.generateEmbeddings(event);

            log.info(
                    "Successfully processed embeddings for documentId={}",
                    event.getDocumentId()
            );

        } catch (Exception ex) {

            log.error(
                    "Embedding generation failed for documentId={}",
                    event.getDocumentId(),
                    ex
            );

            // In production, consider publishing to a retry topic or dead-letter topic (DLT)
            throw ex;
        }
    }

}