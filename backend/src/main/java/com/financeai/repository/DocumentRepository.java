package com.financeai.repository;

import com.financeai.entity.Document;
import com.financeai.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DocumentRepository extends JpaRepository<Document, Long> {

    /**
     * Documents uploaded by a user.
     */
    List<Document> findByUploadedBy(User user);

    /**
     * Paginated documents uploaded by a user.
     */
    Page<Document> findByUploadedBy(User user, Pageable pageable);

    /**
     * Find document by filename.
     */
    List<Document> findByFileNameContainingIgnoreCase(String fileName);

    /**
     * Find indexed documents.
     */
    List<Document> findByIndexedTrue();

    /**
     * Find non-indexed documents.
     */
    List<Document> findByIndexedFalse();

    /**
     * Count uploaded documents.
     */
    long countByUploadedBy(User user);

    /**
     * Count indexed documents.
     */
    long countByIndexedTrue();

    /**
     * Check duplicate filename for a user.
     */
    boolean existsByUploadedByAndFileName(
            User user,
            String fileName
    );

}