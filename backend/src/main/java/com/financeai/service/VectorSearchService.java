package com.financeai.service;

import com.financeai.ai.VectorRetriever;
import com.financeai.dto.SearchRequest;
import com.financeai.dto.SearchResponse;
import com.financeai.repository.DocumentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class VectorSearchService {

    private final VectorRetriever vectorRetriever;
    @SuppressWarnings("unused")
private final DocumentRepository documentRepository;

    /**
     * Semantic search over pgvector embeddings
     */
    @Transactional(readOnly = true)
    public List<SearchResponse> semanticSearch(SearchRequest request,
                                               String username) {

        log.info("Semantic search initiated by user={}, query={}",
                username, request.getQuery());

        List<String> contextChunks =
                vectorRetriever.retrieveContext(
                        request.getQuery(),
                        request.getTopK()
                );

        return contextChunks.stream()
                .map(chunk -> SearchResponse.builder()
                        .content(chunk)
                        .similarityScore(null) // can be enhanced using vector score
                        .documentName(extractDocumentName(chunk))
                        .build()
                )
                .toList();
    }

    /**
     * Optional: fallback metadata enrichment
     */
    private String extractDocumentName(String chunk) {

        // Simple heuristic fallback (can be improved with metadata join)
        return "Financial Document";

    }
}