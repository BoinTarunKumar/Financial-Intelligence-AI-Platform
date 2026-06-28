import axiosInstance from "./axiosConfig";

/**
 * Ask AI Assistant (RAG Chat)
 */
export const askQuestion = async (question) => {

    const response = await axiosInstance.post(
        "/chat",
        {
            question
        }
    );

    return response.data;
};

/**
 * Continue Existing Conversation
 */
export const continueConversation = async (
    conversationId,
    question
) => {

    const response = await axiosInstance.post(
        `/chat/${conversationId}`,
        {
            question
        }
    );

    return response.data;
};

/**
 * Get Chat History
 */
export const getChatHistory = async () => {

    const response = await axiosInstance.get(
        "/chat/history"
    );

    return response.data;
};

/**
 * Get Conversation Details
 */
export const getConversation = async (conversationId) => {

    const response = await axiosInstance.get(
        `/chat/history/${conversationId}`
    );

    return response.data;
};

/**
 * Delete Conversation
 */
export const deleteConversation = async (conversationId) => {

    const response = await axiosInstance.delete(
        `/chat/history/${conversationId}`
    );

    return response.data;
};

/**
 * Clear Complete Chat History
 */
export const clearChatHistory = async () => {

    const response = await axiosInstance.delete(
        "/chat/history"
    );

    return response.data;
};