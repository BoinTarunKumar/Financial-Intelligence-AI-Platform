package com.financeai.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.financeai.dto.SearchRequest;
import com.financeai.dto.SearchResponse;
import com.financeai.service.SearchService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(SearchController.class)
@AutoConfigureMockMvc(addFilters = false)
class SearchControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private SearchService searchService;

    @Test
    @DisplayName("Should return semantic search results")
    void shouldReturnSearchResults() throws Exception {

        SearchRequest request = SearchRequest.builder()
                .query("Revenue growth for 2025")
                .build();

        SearchResponse response1 = SearchResponse.builder()
                .documentId(1L)
                .documentName("Annual_Report_2025.pdf")
                .content("Revenue increased by 18% during FY2025.")
                .similarityScore(0.96)
                .build();

        SearchResponse response2 = SearchResponse.builder()
                .documentId(2L)
                .documentName("Financial_Summary.pdf")
                .content("Total annual revenue exceeded expectations.")
                .similarityScore(0.92)
                .build();

        when(searchService.semanticSearch(any(SearchRequest.class)))
                .thenReturn(List.of(response1, response2));

        mockMvc.perform(post("/api/search")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].documentName")
                        .value("Annual_Report_2025.pdf"))
                .andExpect(jsonPath("$[0].similarityScore")
                        .value(0.96))
                .andExpect(jsonPath("$[1].documentName")
                        .value("Financial_Summary.pdf"));

        verify(searchService).semanticSearch(any(SearchRequest.class));
    }

    @Test
    @DisplayName("Should return validation error for empty search query")
    void shouldReturnValidationError() throws Exception {

        SearchRequest request = SearchRequest.builder()
                .query("")
                .build();

        mockMvc.perform(post("/api/search")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))

                .andExpect(status().isBadRequest());
    }

}