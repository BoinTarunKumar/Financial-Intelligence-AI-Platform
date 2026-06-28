package com.financeai.dto;

import lombok.Data;

@Data
public class DocumentUploadEvent {
    private Long documentId;
    private String storagePath;
}
