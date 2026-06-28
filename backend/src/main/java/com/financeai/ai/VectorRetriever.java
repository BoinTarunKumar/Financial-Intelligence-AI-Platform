package com.financeai.ai;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class VectorRetriever {

    private final VectorStore vectorStore;

    /**
     * Retrieve similar documents from pgvector.
     *
     * @param query User question
     * @param topK Number of matching chunks
     * @return Matching documents
     */
    @SuppressWarnings("null")
    public List<Document> retrieveDocuments(String query, Integer topK) {

        SearchRequest request = SearchRequest.builder()
                .query(query)
                .topK(topK)
                .build();

        return vectorStore.similaritySearch(request);

    }

    /**
     * Retrieve only chunk text.
     */
    @SuppressWarnings("null")
    public List<String> retrieveContext(String query, Integer topK) {

        return retrieveDocuments(query, topK)
                .stream()
                .map(Document::getText)
                .toList();

    }

}