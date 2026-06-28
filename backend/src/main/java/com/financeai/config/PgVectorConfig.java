package com.financeai.config;

import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.ai.embedding.EmbeddingModel;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@Configuration
public class PgVectorConfig {

    /**
     * PgVector Store Bean
     *
     * Stores document embeddings
     * inside PostgreSQL.
     */
    @SuppressWarnings("null")
    @Bean
    public VectorStore vectorStore(
            DataSource dataSource,
            EmbeddingModel embeddingModel) {

        return PgVectorStore.builder((JdbcTemplate) dataSource, embeddingModel)
                .build();
    }

}