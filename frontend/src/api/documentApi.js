import axiosInstance from "./axiosConfig";

/**
 * Upload Financial Document
 */
export const uploadDocument = async (file) => {

    const formData = new FormData();

    formData.append("file", file);

    const response = await axiosInstance.post(
        "/documents/upload",
        formData,
        {
            headers: {
                "Content-Type": "multipart/form-data"
            }
        }
    );

    return response.data;
};

/**
 * Get All Uploaded Documents
 */
export const getAllDocuments = async () => {

    const response = await axiosInstance.get(
        "/documents"
    );

    return response.data;
};

/**
 * Get Document By Id
 */
export const getDocumentById = async (documentId) => {

    const response = await axiosInstance.get(
        `/documents/${documentId}`
    );

    return response.data;
};

/**
 * Delete Document
 */
export const deleteDocument = async (documentId) => {

    const response = await axiosInstance.delete(
        `/documents/${documentId}`
    );

    return response.data;
};

/**
 * Download Document
 */
export const downloadDocument = async (documentId) => {

    const response = await axiosInstance.get(
        `/documents/download/${documentId}`,
        {
            responseType: "blob"
        }
    );

    return response.data;
};

/**
 * Search Uploaded Documents
 */
export const searchDocuments = async (keyword) => {

    const response = await axiosInstance.get(
        `/documents/search`,
        {
            params: {
                keyword
            }
        }
    );

    return response.data;
};