package com.financeai.service;

import com.financeai.kafka.KafkaTopics;
import com.financeai.dto.ChatAnalytics;
import com.financeai.dto.ChatResponse;
import com.financeai.dto.DocumentUploadEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class KafkaProducerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    /**
     * Publish document upload event
     */
    @SuppressWarnings("null")
    public void publishDocumentUpload(DocumentUploadEvent event) {

        log.info("Publishing DocumentUploadEvent for documentId={}", event.getDocumentId());

        kafkaTemplate.send(
                KafkaTopics.DOCUMENT_UPLOAD_TOPIC,
                event.getDocumentId().toString(),
                event
        );

    }

    /**
     * Publish chat response event
     */
    @SuppressWarnings("null")
    public void publishChatResponse(ChatResponse event) {

        log.info("Publishing ChatResponseEvent for conversationId={}", event.getConversationId());

        kafkaTemplate.send(
                KafkaTopics.CHAT_RESPONSE_TOPIC,
                event.getConversationId(),
                event
        );

    }

    /**
     * Publish chat analytics event
     */
    @SuppressWarnings("null")
    public void publishChatAnalytics(ChatAnalytics event) {

        log.info("Publishing ChatAnalyticsEvent for userId={}", event.getUserId());

        kafkaTemplate.send(
                KafkaTopics.CHAT_ANALYTICS_TOPIC,
                event.getUserId().toString(),
                event
        );

    }

}