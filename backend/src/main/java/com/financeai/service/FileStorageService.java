package com.financeai.service;

import org.springframework.stereotype.Service;

@Service
public class FileStorageService {
    public String extractText(String storagePath) {
        // Implement your Apache Tika, PDFBox, or file text extraction logic here
        return "Extracted file content text goes here...";
    }
}
