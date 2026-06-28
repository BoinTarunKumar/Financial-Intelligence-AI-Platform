package com.financeai.util;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;

import static org.junit.jupiter.api.Assertions.*;

class FileUtilTest {

    @Test
    @DisplayName("Should return file extension")
    void shouldReturnFileExtension() {

        String extension =
                FileUtil.getFileExtension("financial-report.pdf");

        assertEquals("pdf", extension);
    }

    @Test
    @DisplayName("Should return generated unique file name")
    void shouldGenerateUniqueFileName() {

        String generatedName =
                FileUtil.generateUniqueFileName("financial-report.pdf");

        assertNotNull(generatedName);

        assertTrue(generatedName.endsWith(".pdf"));

        assertNotEquals(
                "financial-report.pdf",
                generatedName
        );
    }

    @Test
    @DisplayName("Should validate supported PDF file")
    void shouldValidatePdfFile() {

        MockMultipartFile file =
                new MockMultipartFile(
                        "file",
                        "financial-report.pdf",
                        "application/pdf",
                        "Dummy PDF".getBytes()
                );

        assertTrue(
                FileUtil.isSupportedFile(file)
        );
    }

    @Test
    @DisplayName("Should validate supported DOCX file")
    void shouldValidateDocxFile() {

        MockMultipartFile file =
                new MockMultipartFile(
                        "file",
                        "financial.docx",
                        "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
                        "Dummy".getBytes()
                );

        assertTrue(
                FileUtil.isSupportedFile(file)
        );
    }

    @Test
    @DisplayName("Should reject unsupported file type")
    void shouldRejectUnsupportedFile() {

        MockMultipartFile file =
                new MockMultipartFile(
                        "file",
                        "image.png",
                        "image/png",
                        new byte[]{1,2,3}
                );

        assertFalse(
                FileUtil.isSupportedFile(file)
        );
    }

    @Test
    @DisplayName("Should reject empty file")
    void shouldRejectEmptyFile() {

        MockMultipartFile file =
                new MockMultipartFile(
                        "file",
                        "empty.pdf",
                        "application/pdf",
                        new byte[0]
                );

        assertFalse(
                FileUtil.isValidFile(file)
        );
    }

    @Test
    @DisplayName("Should format file size")
    void shouldFormatFileSize() {

        String size =
                FileUtil.formatFileSize(1048576L);

        assertEquals("1.00 MB", size);
    }

}