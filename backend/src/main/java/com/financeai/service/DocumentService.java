package com.financeai.service;

import com.financeai.dto.UploadDocumentResponse;
import com.financeai.entity.Document;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface DocumentService {

    UploadDocumentResponse uploadDocument(
            MultipartFile file);

    List<Document> getAllDocuments();

    Document getDocumentById(
            Long documentId);

    void deleteDocument(
            Long documentId);

}