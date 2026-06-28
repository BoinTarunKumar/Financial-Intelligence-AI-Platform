package com.financeai.service;

import com.financeai.kafka.KafkaTopics;
import com.financeai.dto.ChatAnalytics;
import com.financeai.dto.ChatResponse;
import com.financeai.dto.DocumentUploadEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class KafkaConsumerService {

    private final EmbeddingService embeddingService;

    /**
     * Consume document upload events and trigger embedding pipeline
     */
    @KafkaListener(
            topics = KafkaTopics.DOCUMENT_UPLOAD_TOPIC,
            groupId = "embedding-group"
    )
    public void consumeDocumentUpload(DocumentUploadEvent event,
                                      @Header(KafkaHeaders.RECEIVED_KEY) String key) {

        log.info("Consumed DocumentUploadEvent with key={}", key);

        embeddingService.generateEmbeddings(event);
    }

    /**
     * Consume chat response events (for analytics, logging, auditing)
     */
    @KafkaListener(
            topics = KafkaTopics.CHAT_RESPONSE_TOPIC,
            groupId = "chat-response-group"
    )
    public void consumeChatResponse(ChatResponse event,
                                    @Header(KafkaHeaders.RECEIVED_KEY) String key) {

        log.info("Consumed ChatResponseEvent conversationId={}", key);

        // Extend: store analytics, update metrics, push notifications
    }

    /**
     * Consume chat analytics events
     */
    @KafkaListener(
            topics = KafkaTopics.CHAT_ANALYTICS_TOPIC,
            groupId = "chat-analytics-group"
    )
    public void consumeChatAnalytics(ChatAnalytics event,
                                     @Header(KafkaHeaders.RECEIVED_KEY) String key) {

        log.info("Consumed ChatAnalyticsEvent userId={}", key);

        // Extend: write to analytics DB / dashboard / BI tools
    }
}