package com.financeai.kafka;

import com.financeai.dto.DocumentUploadEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class DocumentUploadProducer {

    public static final String TOPIC = "document-upload-topic";

    private final KafkaTemplate<String, DocumentUploadEvent> kafkaTemplate;

    /**
     * Publish document upload event.
     */
    @SuppressWarnings("null")
    public void publishDocumentUploaded(DocumentUploadEvent event) {

        log.info("Publishing document upload event for documentId={}",
                event.getDocumentId());

        kafkaTemplate.send(
                TOPIC,
                event.getDocumentId().toString(),
                event
        );

        log.info("Document upload event published successfully.");
    }

}