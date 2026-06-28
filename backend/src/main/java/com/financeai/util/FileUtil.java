package com.financeai.util;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

public final class FileUtil {

    private FileUtil() {
    }

    /**
     * Generate unique filename.
     */
    public static String generateFileName(String originalName) {

        String extension = "";

        if (originalName != null &&
                originalName.contains(".")) {

            extension =
                    originalName.substring(originalName.lastIndexOf("."));

        }

        return UUID.randomUUID() + extension;

    }

    /**
     * Save uploaded file.
     */
    @SuppressWarnings("null")
    public static Path saveFile(MultipartFile file,
                                String uploadDirectory)
            throws IOException {

        Files.createDirectories(Path.of(uploadDirectory));

        String fileName =
                generateFileName(file.getOriginalFilename());

        Path destination =
                Path.of(uploadDirectory, fileName);

        file.transferTo(destination);

        return destination;

    }

    /**
     * Delete file.
     */
    public static void deleteFile(Path path)
            throws IOException {

        Files.deleteIfExists(path);

    }

    /**
     * Validate uploaded file.
     */
    public static boolean isValidFile(MultipartFile file) {

        return file != null
                && !file.isEmpty()
                && file.getSize() <= Constants.MAX_FILE_SIZE;

    }

}