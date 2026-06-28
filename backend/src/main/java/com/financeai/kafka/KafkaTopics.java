package com.financeai.kafka;

public final class KafkaTopics {

    private KafkaTopics() {
        // Prevent instantiation
    }

    /**
     * Published when a document is uploaded.
     */
    public static final String DOCUMENT_UPLOAD_TOPIC =
            "document-upload-topic";

    /**
     * Published after embeddings are generated.
     */
    public static final String DOCUMENT_EMBEDDING_TOPIC =
            "document-embedding-topic";

    /**
     * Published whenever a user chats with AI.
     */
    public static final String CHAT_REQUEST_TOPIC =
            "chat-request-topic";

    /**
     * Published after AI generates a response.
     */
    public static final String CHAT_RESPONSE_TOPIC =
            "chat-response-topic";

    /**
     * Stores chat analytics events.
     */
    public static final String CHAT_ANALYTICS_TOPIC =
            "chat-analytics-topic";

    /**
     * Notification events.
     */
    public static final String NOTIFICATION_TOPIC =
            "notification-topic";

    /**
     * Audit logs.
     */
    public static final String AUDIT_LOG_TOPIC =
            "audit-log-topic";

    /**
     * Dead Letter Topic.
     */
    public static final String DEAD_LETTER_TOPIC =
            "dead-letter-topic";

}