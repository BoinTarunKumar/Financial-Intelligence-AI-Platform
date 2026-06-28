package com.financeai.service;

import com.financeai.ai.EmbeddingGenerator;
import com.financeai.entity.Document;
import com.financeai.entity.Embedding;
import com.financeai.dto.DocumentUploadEvent;
import com.financeai.repository.DocumentRepository;
import com.financeai.repository.EmbeddingRepository;
import com.financeai.util.Constants;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmbeddingService {

    private final DocumentRepository documentRepository;
    private final EmbeddingRepository embeddingRepository;
    private final EmbeddingGenerator embeddingGenerator;
    private final FileStorageService fileStorageService;

    /**
     * Main pipeline triggered from Kafka consumer
     */
    @SuppressWarnings("null")
    @Transactional
    public void generateEmbeddings(DocumentUploadEvent event) {

        log.info("Starting embedding pipeline for documentId={}", event.getDocumentId());

        Document document = documentRepository.findById(event.getDocumentId())
                .orElseThrow(() ->
                        new RuntimeException("Document not found: " + event.getDocumentId())
                );

        String fullText = fileStorageService.extractText(event.getStoragePath());

        List<String> chunks = chunkText(fullText);

        List<float[]> vectors = embeddingGenerator.generateEmbeddings(chunks);

        List<Embedding> embeddings = new ArrayList<>();

        for (int i = 0; i < chunks.size(); i++) {

            Embedding embedding = Embedding.builder()
                    .document(document)
                    .chunkNumber(i)                 // FIX: Changed from chunkIndex to chunkNumber
                    .chunkText(chunks.get(i))       // FIX: Changed from content to chunkText
                    .vectorId(java.util.UUID.randomUUID().toString()) // FIX: Required field (nullable = false)
                    .embeddingModel("text-embedding-3-small")        // FIX: Required field (nullable = false)
                    .dimensions(vectors.get(i).length)               // FIX: Sets vector dimensions dynamically
                    .indexed(true)
                    .build();

            embeddings.add(embedding);
        }

        embeddingRepository.saveAll(embeddings);

        document.setIndexed(true);
        documentRepository.save(document);

        log.info("Embedding pipeline completed for documentId={}", document.getId());
    }

    /**
     * Simple chunking logic
     */
    private List<String> chunkText(String text) {

        List<String> chunks = new ArrayList<>();

        int chunkSize = Constants.CHUNK_SIZE;
        int overlap = Constants.CHUNK_OVERLAP;

        int start = 0;

        while (start < text.length()) {

            int end = Math.min(text.length(), start + chunkSize);

            chunks.add(text.substring(start, end));

            start = end - overlap;

            if (start < 0) start = 0;
        }

        return chunks;
    }
}