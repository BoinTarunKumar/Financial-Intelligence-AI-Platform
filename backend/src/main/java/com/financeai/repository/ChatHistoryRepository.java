package com.financeai.repository;

import com.financeai.entity.ChatHistory;
import com.financeai.entity.User;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ChatHistoryRepository extends JpaRepository<ChatHistory, Long> {

    /**
     * Retrieve complete chat history of a user.
     */
    List<ChatHistory> findByUserOrderByCreatedAtDesc(User user);

    /**
     * Retrieve recent chats.
     */
    List<ChatHistory> findByUserOrderByCreatedAtDesc(
            User user,
            Pageable pageable
    );

    /**
     * Retrieve a conversation.
     */
    List<ChatHistory> findByConversationIdOrderByCreatedAtAsc(
            String conversationId
    );

    /**
     * Retrieve a user's conversation.
     */
    List<ChatHistory> findByUserAndConversationIdOrderByCreatedAtAsc(
            User user,
            String conversationId
    );

    /**
     * Delete a conversation.
     */
    void deleteByConversationId(String conversationId);

    /**
     * Delete a user's conversation.
     */
    void deleteByUserAndConversationId(
            User user,
            String conversationId
    );

    /**
     * Count user chats.
     */
    long countByUser(User user);

}