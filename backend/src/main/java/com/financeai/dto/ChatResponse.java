package com.financeai.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatResponse {

    private String conversationId;
    private String question; // Added missing field
    private String answer;
    private List<String> sources; // Renamed from sourceDocuments to sources
    private LocalDateTime timestamp; // Added missing field
    
    private String model;
    private Integer promptTokens;
    private Integer completionTokens;
    private Integer totalTokens;
    private Long responseTime;
}
