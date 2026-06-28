import axiosInstance from "./axiosConfig";

/**
 * Semantic Search using RAG
 */
export const semanticSearch = async (query) => {

    const response = await axiosInstance.post(
        "/search",
        {
            query
        }
    );

    return response.data;
};

/**
 * Search with Filters
 */
export const advancedSearch = async (payload) => {

    const response = await axiosInstance.post(
        "/search/advanced",
        payload
    );

    return response.data;
};

/**
 * Search Similar Documents
 */
export const searchSimilarDocuments = async (documentId) => {

    const response = await axiosInstance.get(
        `/search/similar/${documentId}`
    );

    return response.data;
};

/**
 * Get Recent Searches
 */
export const getRecentSearches = async () => {

    const response = await axiosInstance.get(
        "/search/recent"
    );

    return response.data;
};