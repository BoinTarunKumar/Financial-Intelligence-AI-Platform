package com.financeai.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "embeddings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Embedding {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Document to which this embedding belongs
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "document_id", nullable = false)
    private Document document;

    /**
     * Chunk number within the document
     */
    @Column(nullable = false)
    private Integer chunkNumber;

    /**
     * Text content used to generate the embedding
     */
    @Lob
    @Column(nullable = false)
    private String chunkText;

    /**
     * Spring AI/OpenAI generated vector id
     */
    @Column(nullable = false, unique = true)
    private String vectorId;

    /**
     * Embedding model
     * Example:
     * text-embedding-3-small
     * text-embedding-3-large
     */
    @Column(nullable = false)
    private String embeddingModel;

    /**
     * Embedding dimension
     */
    private Integer dimensions;

    /**
     * Whether embedding was successfully stored
     */
    private boolean indexed;

    /**
     * Created Timestamp
     */
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }

}