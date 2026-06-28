package com.financeai.repository;

import com.financeai.entity.Document;
import com.financeai.entity.Role;
import com.financeai.entity.User;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class DocumentRepositoryTest {

    @Autowired
    private DocumentRepository documentRepository;

    @Autowired
    private UserRepository userRepository;

    private User user;

    private Document document;

    @BeforeEach
    void setUp() {

        documentRepository.deleteAll();
        userRepository.deleteAll();

        user = User.builder()
                .firstName("Tarun")
                .lastName("Kumar")
                .email("tarun@gmail.com")
                .password("password")
                .roles(Set.of(Role.ROLE_USER))
                .enabled(true)
                .accountNonExpired(true)
                .accountNonLocked(true)
                .credentialsNonExpired(true)
                .build();

        user = userRepository.save(user);

        document = Document.builder()
                .fileName("financial-report.pdf")
                .originalFileName("financial-report.pdf")
                .contentType("application/pdf")
                .fileSize(1024L)
                .uploadedPath("/uploads/financial-report.pdf")
                .status("UPLOADED")
                .processed(false)
                .embeddingGenerated(false)
                .uploadedBy(user)
                .build();

        documentRepository.save(document);
    }

    @Test
    @DisplayName("Should save document successfully")
    void shouldSaveDocumentSuccessfully() {

        List<Document> documents = documentRepository.findAll();

        assertEquals(1, documents.size());

        assertEquals(
                "financial-report.pdf",
                documents.get(0).getFileName()
        );
    }

    @Test
    @DisplayName("Should find document by id")
    void shouldFindDocumentById() {

        Document savedDocument =
                documentRepository.findAll().get(0);

        Document result =
                documentRepository.findById(savedDocument.getId())
                        .orElse(null);

        assertNotNull(result);

        assertEquals(
                "financial-report.pdf",
                result.getFileName()
        );
    }

    @Test
    @DisplayName("Should find documents by status")
    void shouldFindDocumentsByStatus() {

        List<Document> documents =
                documentRepository.findByStatus("UPLOADED");

        assertEquals(1, documents.size());

        assertEquals(
                "UPLOADED",
                documents.get(0).getStatus()
        );
    }

    @Test
    @DisplayName("Should find documents uploaded by user")
    void shouldFindDocumentsByUploadedBy() {

        List<Document> documents =
                documentRepository.findByUploadedBy(user);

        assertEquals(1, documents.size());

        assertEquals(
                user.getEmail(),
                documents.get(0)
                        .getUploadedBy()
                        .getEmail()
        );
    }

    @Test
    @DisplayName("Should delete document successfully")
    void shouldDeleteDocumentSuccessfully() {

        Document savedDocument =
                documentRepository.findAll().get(0);

        documentRepository.delete(savedDocument);

        assertTrue(
                documentRepository.findAll().isEmpty()
        );
    }

}