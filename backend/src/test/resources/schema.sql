-- =====================================================
-- Financial Intelligence AI Platform
-- PostgreSQL + pgvector Schema
-- =====================================================

-- Enable pgvector extension
CREATE EXTENSION IF NOT EXISTS vector;

--------------------------------------------------------
-- USERS
--------------------------------------------------------

CREATE TABLE IF NOT EXISTS users (

    id BIGSERIAL PRIMARY KEY,

    first_name VARCHAR(100) NOT NULL,

    last_name VARCHAR(100) NOT NULL,

    email VARCHAR(255) UNIQUE NOT NULL,

    password VARCHAR(255) NOT NULL,

    enabled BOOLEAN DEFAULT TRUE,

    account_non_expired BOOLEAN DEFAULT TRUE,

    account_non_locked BOOLEAN DEFAULT TRUE,

    credentials_non_expired BOOLEAN DEFAULT TRUE,

    created_at TIMESTAMP,

    updated_at TIMESTAMP

);

--------------------------------------------------------
-- USER ROLES
--------------------------------------------------------

CREATE TABLE IF NOT EXISTS user_roles (

    user_id BIGINT NOT NULL,

    role VARCHAR(50) NOT NULL,

    CONSTRAINT fk_user_role
        FOREIGN KEY(user_id)
        REFERENCES users(id)
        ON DELETE CASCADE

);

--------------------------------------------------------
-- DOCUMENTS
--------------------------------------------------------

CREATE TABLE IF NOT EXISTS documents (

    id BIGSERIAL PRIMARY KEY,

    file_name VARCHAR(255),

    original_file_name VARCHAR(255),

    content_type VARCHAR(100),

    file_size BIGINT,

    uploaded_path TEXT,

    extracted_text TEXT,

    embedding_generated BOOLEAN DEFAULT FALSE,

    processed BOOLEAN DEFAULT FALSE,

    status VARCHAR(50),

    uploaded_by BIGINT,

    uploaded_at TIMESTAMP,

    processed_at TIMESTAMP,

    CONSTRAINT fk_uploaded_by
        FOREIGN KEY(uploaded_by)
        REFERENCES users(id)

);

--------------------------------------------------------
-- EMBEDDINGS
--------------------------------------------------------

CREATE TABLE IF NOT EXISTS embeddings (

    id BIGSERIAL PRIMARY KEY,

    document_id BIGINT NOT NULL,

    chunk_index INTEGER,

    chunk_text TEXT,

    embedding VECTOR(1536),

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_embedding_document
        FOREIGN KEY(document_id)
        REFERENCES documents(id)
        ON DELETE CASCADE

);

--------------------------------------------------------
-- CHAT HISTORY
--------------------------------------------------------

CREATE TABLE IF NOT EXISTS chat_history (

    id BIGSERIAL PRIMARY KEY,

    user_id BIGINT,

    prompt TEXT,

    response TEXT,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_chat_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)

);

--------------------------------------------------------
-- Vector Similarity Index
--------------------------------------------------------

CREATE INDEX IF NOT EXISTS idx_embedding_vector
ON embeddings
USING hnsw (embedding vector_cosine_ops);