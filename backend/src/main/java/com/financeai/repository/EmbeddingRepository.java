package com.financeai.repository;

import com.financeai.entity.Document;
import com.financeai.entity.Embedding;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmbeddingRepository extends JpaRepository<Embedding, Long> {

    /**
     * Retrieve all embeddings for a document.
     */
    List<Embedding> findByDocument(Document document);

    /**
     * Retrieve all embeddings by document id.
     */
    List<Embedding> findByDocumentId(Long documentId);

    /**
     * Check if embeddings exist for a document.
     */
    boolean existsByDocument(Document document);

    /**
     * Count embeddings belonging to a document.
     */
    long countByDocument(Document document);

    /**
     * Delete embeddings when a document is removed.
     */
    void deleteByDocument(Document document);

}