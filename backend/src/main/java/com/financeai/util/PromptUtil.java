package com.financeai.util;

import java.util.List;

public final class PromptUtil {

    private PromptUtil() {
    }

    public static String buildPrompt(String question,
                                     List<String> context) {

        StringBuilder builder = new StringBuilder();

        builder.append("""
                You are an AI Financial Analyst.

                Answer ONLY from the supplied context.

                If the answer is unavailable,
                reply that the information
                could not be found.

                ----------------------------

                Context:

                """);

        context.forEach(chunk ->
                builder.append(chunk).append("\n\n"));

        builder.append("----------------------------\n");

        builder.append("Question:\n");

        builder.append(question);

        builder.append("\n\nAnswer:");

        return builder.toString();

    }

}