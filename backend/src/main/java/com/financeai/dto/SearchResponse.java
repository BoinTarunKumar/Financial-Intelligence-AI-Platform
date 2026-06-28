package com.financeai.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SearchResponse {

    /**
     * Document Id
     */
    private Long documentId;

    /**
     * Document Name
     */
    private String documentName;

    /**
     * Retrieved Chunk
     */
    private String content;

    /**
     * Similarity Score
     */
    private Double similarityScore;

}