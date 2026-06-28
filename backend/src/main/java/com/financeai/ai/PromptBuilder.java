package com.financeai.ai;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PromptBuilder {

    private static final String SYSTEM_PROMPT = """
            You are an AI Financial Analyst.

            Your job is to answer questions ONLY using the supplied financial documents.

            Rules:

            1. Answer only from the provided context.
            2. Do not hallucinate.
            3. If the answer is unavailable, say:
               "The information could not be found in the uploaded documents."
            4. Give concise and professional financial answers.
            5. Mention important figures whenever available.
            """;

    /**
     * Builds RAG prompt using retrieved document chunks.
     */
    public String buildPrompt(String question,
                              List<String> contextChunks) {

        StringBuilder builder = new StringBuilder();

        builder.append(SYSTEM_PROMPT);

        builder.append("\n\n");

        builder.append("Context:\n");

        builder.append("------------------------------------\n");

        for (String chunk : contextChunks) {

            builder.append(chunk);

            builder.append("\n\n");

        }

        builder.append("------------------------------------\n");

        builder.append("\n");

        builder.append("Question:\n");

        builder.append(question);

        builder.append("\n\n");

        builder.append("Answer:");

        return builder.toString();

    }

}