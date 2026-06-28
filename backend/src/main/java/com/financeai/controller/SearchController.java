package com.financeai.controller;

import com.financeai.dto.ApiResponse;
import com.financeai.dto.SearchRequest;
import com.financeai.dto.SearchResponse;
import com.financeai.service.VectorSearchService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/search")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SearchController {

    private final VectorSearchService vectorSearchService;

    /**
     * Semantic Search
     */
    @PostMapping
    public ResponseEntity<ApiResponse<List<SearchResponse>>> semanticSearch(
            @Valid @RequestBody SearchRequest request,
            Authentication authentication) {

        List<SearchResponse> response =
                vectorSearchService.semanticSearch(
                        request,
                        authentication.getName()
                );

        return ResponseEntity.ok(
                ApiResponse.<List<SearchResponse>>builder()
                        .success(true)
                        .message("Semantic search completed successfully.")
                        .status(HttpStatus.OK.value())
                        .data(response)
                        .build()
        );
    }

    /**
     * Search Similar Documents
     */
    @GetMapping("/similar")
    public ResponseEntity<ApiResponse<List<SearchResponse>>> searchSimilarDocuments(
            @RequestParam String query,
            @RequestParam(defaultValue = "5") Integer topK,
            Authentication authentication) {

        SearchRequest request = SearchRequest.builder()
                .query(query)
                .topK(topK)
                .build();

        List<SearchResponse> response =
                vectorSearchService.semanticSearch(
                        request,
                        authentication.getName()
                );

        return ResponseEntity.ok(
                ApiResponse.<List<SearchResponse>>builder()
                        .success(true)
                        .message("Similar documents retrieved successfully.")
                        .status(HttpStatus.OK.value())
                        .data(response)
                        .build()
        );
    }

}