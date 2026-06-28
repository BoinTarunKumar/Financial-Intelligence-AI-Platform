package com.financeai.service;

import com.financeai.dto.SearchRequest;
import com.financeai.dto.SearchResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SearchServiceTest {

    @Mock
    private VectorSearchService vectorSearchService;

    @InjectMocks
    private SearchService searchService;

    private SearchRequest request;

    @BeforeEach
    void setUp() {

        request = SearchRequest.builder()
                .query("Revenue growth in FY2025")
                .build();
    }

    @Test
    @DisplayName("Should return semantic search results")
    void shouldReturnSemanticSearchResults() {

        List<SearchResponse> expectedResults = List.of(

                SearchResponse.builder()
                        .documentId(1L)
                        .documentName("Annual_Report_2025.pdf")
                        .content("Revenue increased by 18% during FY2025.")
                        .similarityScore(0.97)
                        .build(),

                SearchResponse.builder()
                        .documentId(2L)
                        .documentName("Financial_Summary.pdf")
                        .content("Revenue growth exceeded expectations.")
                        .similarityScore(0.93)
                        .build()

        );

        when(vectorSearchService.semanticSearch(anyString()))
                .thenReturn(expectedResults);

        List<SearchResponse> results =
                searchService.semanticSearch(request);

        assertNotNull(results);

        assertEquals(2, results.size());

        assertEquals(
                "Annual_Report_2025.pdf",
                results.get(0).getDocumentName()
        );

        verify(vectorSearchService)
                .semanticSearch(request.getQuery());
    }

    @Test
    @DisplayName("Should return empty list when no document matches")
    void shouldReturnEmptyList() {

        when(vectorSearchService.semanticSearch(anyString()))
                .thenReturn(List.of());

        List<SearchResponse> results =
                searchService.semanticSearch(request);

        assertTrue(results.isEmpty());

        verify(vectorSearchService)
                .semanticSearch(request.getQuery());
    }

    @Test
    @DisplayName("Should throw exception when vector search fails")
    void shouldThrowExceptionWhenVectorSearchFails() {

        when(vectorSearchService.semanticSearch(anyString()))
                .thenThrow(new RuntimeException("Vector search failed"));

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> searchService.semanticSearch(request)
        );

        assertEquals(
                "Vector search failed",
                exception.getMessage()
        );
    }

}