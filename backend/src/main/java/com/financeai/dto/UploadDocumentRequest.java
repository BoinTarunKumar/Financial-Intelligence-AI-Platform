package com.financeai.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UploadDocumentRequest {

    /**
     * Optional document title
     */
    @NotBlank(message = "Document title is required")
    private String title;

    /**
     * Optional description
     */
    private String description;

    /**
     * Category
     * Example:
     * Financial Report
     * Balance Sheet
     * Audit Report
     * Invoice
     */
    @NotBlank(message = "Category is required")
    private String category;

}