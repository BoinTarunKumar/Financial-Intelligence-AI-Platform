package com.financeai.service;

import com.financeai.ai.PromptBuilder;
import com.financeai.ai.ResponseGenerator;
import com.financeai.ai.VectorRetriever;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class RAGService {

    private final VectorRetriever vectorRetriever;
    private final PromptBuilder promptBuilder;
    private final ResponseGenerator responseGenerator;

    /**
     * End-to-end RAG pipeline
     */
    public String askQuestion(String question, Integer topK) {

        log.info("RAG pipeline started for question={}", question);

        List<String> context = vectorRetriever.retrieveContext(
                question,
                topK == null ? 5 : topK
        );

        String prompt = promptBuilder.buildPrompt(question, context);

        String response = responseGenerator.generateResponse(prompt);

        log.info("RAG pipeline completed");

        return response;
    }

    /**
     * RAG with context only (useful for debugging / search APIs)
     */
    public List<String> retrieveContext(String question, Integer topK) {

        return vectorRetriever.retrieveContext(
                question,
                topK == null ? 5 : topK
        );
    }
}