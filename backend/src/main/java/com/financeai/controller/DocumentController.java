package com.financeai.controller;

import com.financeai.dto.UploadDocumentResponse;
import com.financeai.entity.Document;
import com.financeai.service.DocumentService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/documents")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DocumentController {

    private final DocumentService documentService;

    /**
     * Upload a financial document.
     * The document will be stored,
     * Kafka event will be published,
     * embeddings will be generated asynchronously.
     */
    @PostMapping(
            value = "/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<UploadDocumentResponse> uploadDocument(
            @RequestParam("file") MultipartFile file) {

        UploadDocumentResponse response =
                documentService.uploadDocument(file);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    /**
     * Retrieve all uploaded documents.
     */
    @GetMapping
    public ResponseEntity<List<Document>> getAllDocuments() {

        return ResponseEntity.ok(
                documentService.getAllDocuments()
        );
    }

    /**
     * Retrieve a document by its ID.
     */
    @GetMapping("/{documentId}")
    public ResponseEntity<Document> getDocumentById(
            @PathVariable Long documentId) {

        return ResponseEntity.ok(
                documentService.getDocumentById(documentId)
        );
    }

    /**
     * Delete a document.
     */
    @DeleteMapping("/{documentId}")
    public ResponseEntity<String> deleteDocument(
            @PathVariable Long documentId) {

        documentService.deleteDocument(documentId);

        return ResponseEntity.ok(
                "Document deleted successfully."
        );
    }

}