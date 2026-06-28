package com.financeai.controller;

import com.financeai.dto.ApiResponse;
import com.financeai.dto.ChatRequest;
import com.financeai.dto.ChatResponse;
import com.financeai.service.ChatService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/chat")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ChatController {

    private final ChatService chatService;

    /**
     * Ask AI a question using RAG
     */
    @PostMapping
    public ResponseEntity<ApiResponse<ChatResponse>> chat(
            @Valid @RequestBody ChatRequest request,
            Authentication authentication) {

        ChatResponse response = chatService.chat(
                request,
                authentication.getName()
        );

        return ResponseEntity.ok(
                ApiResponse.<ChatResponse>builder()
                        .success(true)
                        .message("Response generated successfully.")
                        .status(HttpStatus.OK.value())
                        .data(response)
                        .build()
        );
    }

    /**
     * Retrieve chat history for logged-in user
     */
    @GetMapping("/history")
    public ResponseEntity<ApiResponse<List<ChatResponse>>> getChatHistory(
            Authentication authentication) {

        List<ChatResponse> history =
                chatService.getChatHistory(authentication.getName());

        return ResponseEntity.ok(
                ApiResponse.<List<ChatResponse>>builder()
                        .success(true)
                        .message("Chat history retrieved successfully.")
                        .status(HttpStatus.OK.value())
                        .data(history)
                        .build()
        );
    }

    /**
     * Retrieve a specific conversation
     */
    @GetMapping("/{conversationId}")
    public ResponseEntity<ApiResponse<List<ChatResponse>>> getConversation(
            @PathVariable String conversationId,
            Authentication authentication) {

        List<ChatResponse> conversation =
                chatService.getConversation(
                        conversationId,
                        authentication.getName()
                );

        return ResponseEntity.ok(
                ApiResponse.<List<ChatResponse>>builder()
                        .success(true)
                        .message("Conversation retrieved successfully.")
                        .status(HttpStatus.OK.value())
                        .data(conversation)
                        .build()
        );
    }

    /**
     * Delete a conversation
     */
    @DeleteMapping("/{conversationId}")
    public ResponseEntity<ApiResponse<String>> deleteConversation(
            @PathVariable String conversationId,
            Authentication authentication) {

        chatService.deleteConversation(
                conversationId,
                authentication.getName()
        );

        return ResponseEntity.ok(
                ApiResponse.<String>builder()
                        .success(true)
                        .message("Conversation deleted successfully.")
                        .status(HttpStatus.OK.value())
                        .data("Deleted")
                        .build()
        );
    }

}