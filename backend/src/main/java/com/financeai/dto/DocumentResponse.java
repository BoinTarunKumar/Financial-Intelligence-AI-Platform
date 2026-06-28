package com.financeai.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DocumentResponse {

    private Long id;

    private String fileName;

    private String originalFileName;

    private String contentType;

    private Long fileSize;

    private String storagePath;

    private String uploadedBy;

    private boolean embedded;

    private boolean indexed;

    private Integer chunkCount;

    private LocalDateTime uploadedAt;

    private LocalDateTime updatedAt;

}