package com.financeai.service;

import com.financeai.ai.PromptBuilder;
import com.financeai.ai.ResponseGenerator;
import com.financeai.ai.VectorRetriever;
import com.financeai.dto.ChatRequest;
import com.financeai.dto.ChatResponse;
import com.financeai.entity.ChatHistory;
import com.financeai.entity.User;
import com.financeai.repository.ChatHistoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class ChatService {

    private final VectorRetriever vectorRetriever;
    private final PromptBuilder promptBuilder;
    private final ResponseGenerator responseGenerator;
    private final ChatHistoryRepository chatHistoryRepository;
    private final AuthService authService;

    /**
     * Main RAG chat pipeline
     */
    @SuppressWarnings("null")
@Transactional
    public ChatResponse chat(ChatRequest request, String email) {

        log.info("Chat request received from user={}, question={}",
                email, request.getQuestion());

        User user = authService.findUserByEmail(email);

        String conversationId = request.getConversationId();
        if (conversationId == null || conversationId.isEmpty()) {
            conversationId = UUID.randomUUID().toString();
        }

        List<String> context = vectorRetriever.retrieveContext(
                request.getQuestion(),
                request.getTopK() == null ? 5 : request.getTopK()
        );

        String prompt = promptBuilder.buildPrompt(
                request.getQuestion(),
                context
        );

        String answer = responseGenerator.generateResponse(prompt);

        ChatHistory chatHistory = ChatHistory.builder()
                .user(user)
                .conversationId(conversationId)
                .question(request.getQuestion())
                .answer(answer)
                .createdAt(LocalDateTime.now())
                .build();

        chatHistoryRepository.save(chatHistory);

        return ChatResponse.builder()
                .conversationId(conversationId)
                .question(request.getQuestion())
                .answer(answer)
                .sources(context)
                .timestamp(LocalDateTime.now())
                .build();
    }

    /**
     * Get chat history for user
     */
    @Transactional(readOnly = true)
    public List<ChatResponse> getChatHistory(String email) {

        User user = authService.findUserByEmail(email);

        return chatHistoryRepository.findByUserOrderByCreatedAtDesc(user)
                .stream()
                .map(chat -> ChatResponse.builder()
                        .conversationId(chat.getConversationId())
                        .question(chat.getQuestion())
                        .answer(chat.getAnswer())
                        .timestamp(chat.getCreatedAt())
                        .build()
                )
                .toList();
    }

    /**
     * Get conversation by ID
     */
    @Transactional(readOnly = true)
    public List<ChatResponse> getConversation(String conversationId,
                                              String email) {

        User user = authService.findUserByEmail(email);

        return chatHistoryRepository
                .findByUserAndConversationIdOrderByCreatedAtAsc(user, conversationId)
                .stream()
                .map(chat -> ChatResponse.builder()
                        .conversationId(chat.getConversationId())
                        .question(chat.getQuestion())
                        .answer(chat.getAnswer())
                        .timestamp(chat.getCreatedAt())
                        .build()
                )
                .toList();
    }

    /**
     * Delete conversation
     */
    @Transactional
    public void deleteConversation(String conversationId, String email) {

        User user = authService.findUserByEmail(email);

        chatHistoryRepository.deleteByUserAndConversationId(user, conversationId);

        log.info("Deleted conversationId={} for user={}",
                conversationId, email);
    }
}