package com.financeai.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SearchRequest {

    /**
     * User's semantic search query
     */
    @NotBlank(message = "Search query is required")
    private String query;

    /**
     * Maximum number of matching documents/chunks
     */
    @Builder.Default
    private Integer topK = 5;

}