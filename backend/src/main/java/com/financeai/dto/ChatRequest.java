package com.financeai.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatRequest {

    /**
     * User Question
     */
    @NotBlank(message = "Question cannot be empty")
    private String question;

    /**
     * Number of documents/chunks
     * retrieved from vector database
     */
    @Builder.Default
    private Integer topK = 5;

    /**
     * Conversation Id
     */
    private String conversationId;

}