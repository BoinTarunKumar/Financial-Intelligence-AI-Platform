package com.financeai.util;

public final class Constants {

    private Constants() {
    }

    /* ===========================
       JWT
       =========================== */

    public static final String TOKEN_PREFIX = "Bearer ";

    public static final String AUTHORIZATION = "Authorization";

    /* ===========================
       Redis
       =========================== */

    public static final String CHAT_CACHE = "chat:";

    public static final String SEARCH_CACHE = "search:";

    public static final String DOCUMENT_CACHE = "document:";

    public static final String USER_CACHE = "user:";

    /* ===========================
       Kafka Topics
       =========================== */

    public static final String DOCUMENT_UPLOAD_TOPIC = "document-upload-topic";

    public static final String DOCUMENT_EMBEDDING_TOPIC = "document-embedding-topic";

    public static final String CHAT_ANALYTICS_TOPIC = "chat-analytics-topic";

    /* ===========================
       AI Models
       =========================== */

    public static final String GPT_MODEL = "gpt-4.1";

    public static final String EMBEDDING_MODEL = "text-embedding-3-small";

    /* ===========================
       File Upload
       =========================== */

    public static final String UPLOAD_DIRECTORY = "uploads/";

    public static final long MAX_FILE_SIZE = 20 * 1024 * 1024;

    /* ===========================
       Chunking
       =========================== */

    public static final int CHUNK_SIZE = 1000;

    public static final int CHUNK_OVERLAP = 200;

}