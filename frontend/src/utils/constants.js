/*
==========================================
Application Information
==========================================
*/

export const APP_NAME = "Financial Intelligence AI Platform";

export const APP_VERSION = "1.0.0";

export const COMPANY_NAME = "Financial AI";

/*
==========================================
API Configuration
==========================================
*/

export const API_BASE_URL = "http://localhost:8080/api/v1";

export const REQUEST_TIMEOUT = 30000;

/*
==========================================
Authentication
==========================================
*/

export const ACCESS_TOKEN_KEY = "accessToken";

export const USER_KEY = "user";

export const TOKEN_PREFIX = "Bearer ";

/*
==========================================
Routes
==========================================
*/

export const ROUTES = {

    LOGIN: "/",

    DASHBOARD: "/dashboard",

    UPLOAD: "/upload",

    SEARCH: "/search",

    CHAT: "/chat",

    DOCUMENTS: "/documents",

    PROFILE: "/profile"

};

/*
==========================================
Document Types
==========================================
*/

export const DOCUMENT_TYPES = [

    "ALL",

    "ANNUAL_REPORT",

    "BALANCE_SHEET",

    "INCOME_STATEMENT",

    "CASH_FLOW",

    "SEC_REPORT",

    "FINANCIAL_STATEMENT",

    "INVESTOR_PRESENTATION",

    "EARNINGS_REPORT"

];

/*
==========================================
Search Configuration
==========================================
*/

export const DEFAULT_TOP_K = 5;

export const MAX_TOP_K = 20;

export const DEFAULT_SIMILARITY = 0.75;

export const MIN_SIMILARITY = 0.10;

export const MAX_SIMILARITY = 1.00;

/*
==========================================
Pagination
==========================================
*/

export const PAGE_SIZE = 10;

export const SEARCH_RESULTS_PER_PAGE = 5;

export const CHAT_HISTORY_PAGE_SIZE = 20;

/*
==========================================
Upload Configuration
==========================================
*/

export const MAX_FILE_SIZE = 20 * 1024 * 1024;

export const SUPPORTED_FILE_TYPES = [

    ".pdf",

    ".doc",

    ".docx",

    ".txt",

    ".csv",

    ".xls",

    ".xlsx"

];

/*
==========================================
Document Status
==========================================
*/

export const DOCUMENT_STATUS = {

    UPLOADED: "UPLOADED",

    PROCESSING: "PROCESSING",

    INDEXED: "INDEXED",

    FAILED: "FAILED"

};

/*
==========================================
Chat Configuration
==========================================
*/

export const MAX_CHAT_MESSAGE_LENGTH = 4000;

export const MAX_CHAT_HISTORY = 100;

export const AI_TYPING_DELAY = 1000;

/*
==========================================
Embedding Models
==========================================
*/

export const EMBEDDING_MODEL = "text-embedding-3-small";

export const CHAT_MODEL = "gpt-4.1-mini";

/*
==========================================
Vector Search
==========================================
*/

export const VECTOR_DATABASE = "pgvector";

export const SIMILARITY_METHOD = "COSINE";

/*
==========================================
Kafka Topics
==========================================
*/

export const KAFKA_TOPICS = {

    DOCUMENT_UPLOAD: "document-upload-topic",

    DOCUMENT_INDEXED: "document-indexed-topic",

    CHAT_LOGS: "chat-log-topic"

};

/*
==========================================
Redis Cache
==========================================
*/

export const REDIS_KEYS = {

    USER: "user:",

    DOCUMENT: "document:",

    SEARCH: "search:",

    CHAT: "chat:"

};

/*
==========================================
Snackbar Duration
==========================================
*/

export const SUCCESS_DURATION = 3000;

export const ERROR_DURATION = 5000;

/*
==========================================
Theme Colors
==========================================
*/

export const COLORS = {

    PRIMARY: "#1976d2",

    SECONDARY: "#9c27b0",

    SUCCESS: "#2e7d32",

    WARNING: "#ed6c02",

    ERROR: "#d32f2f",

    INFO: "#0288d1"

};

/*
==========================================
Application Messages
==========================================
*/

export const MESSAGES = {

    LOGIN_SUCCESS: "Login successful.",

    LOGIN_FAILED: "Invalid username or password.",

    LOGOUT_SUCCESS: "Logged out successfully.",

    FILE_UPLOAD_SUCCESS: "Document uploaded successfully.",

    FILE_UPLOAD_FAILED: "Document upload failed.",

    SEARCH_FAILED: "Semantic search failed.",

    CHAT_FAILED: "Unable to generate AI response.",

    SESSION_EXPIRED: "Session expired. Please login again."

};

/*
==========================================
Export Default
==========================================
*/

const Constants = {

    APP_NAME,

    APP_VERSION,

    COMPANY_NAME,

    API_BASE_URL,

    REQUEST_TIMEOUT,

    ACCESS_TOKEN_KEY,

    USER_KEY,

    ROUTES,

    DOCUMENT_TYPES,

    DEFAULT_TOP_K,

    DEFAULT_SIMILARITY,

    PAGE_SIZE,

    MAX_FILE_SIZE,

    SUPPORTED_FILE_TYPES,

    DOCUMENT_STATUS,

    KAFKA_TOPICS,

    REDIS_KEYS,

    COLORS,

    MESSAGES

};

export default Constants;