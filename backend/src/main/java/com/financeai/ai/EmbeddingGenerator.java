package com.financeai.ai;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.embedding.EmbeddingResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class EmbeddingGenerator {

    private final EmbeddingModel embeddingModel;

    /**
     * Generate embedding for a single text chunk.
     */
    @SuppressWarnings("null")
public float[] generateEmbedding(String text) {

        EmbeddingResponse response =
                embeddingModel.embedForResponse(List.of(text));

        return response.getResults()
                .getFirst()
                .getOutput();
    }

    /**
     * Generate embeddings for multiple chunks.
     */
    @SuppressWarnings("null")
public List<float[]> generateEmbeddings(List<String> chunks) {

        EmbeddingResponse response =
                embeddingModel.embedForResponse(chunks);

        return response.getResults()
                .stream()
                .map(result -> result.getOutput())
                .toList();
    }
}
