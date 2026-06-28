import axiosInstance from "./axiosConfig";

const AUTH_BASE_URL = "/auth";

/**
 * Register User
 */
export const register = async (payload) => {

    const response = await axiosInstance.post(
        `${AUTH_BASE_URL}/register`,
        payload
    );

    return response.data;
};

/**
 * Login User
 */
export const login = async (payload) => {

    const response = await axiosInstance.post(
        `${AUTH_BASE_URL}/login`,
        payload
    );

    return response.data;
};

/**
 * Refresh JWT Token
 */
export const refreshToken = async (refreshToken) => {

    const response = await axiosInstance.post(
        `${AUTH_BASE_URL}/refresh-token`,
        {
            refreshToken
        }
    );

    return response.data;
};

/**
 * Logout
 */
export const logout = async () => {

    const response = await axiosInstance.post(
        `${AUTH_BASE_URL}/logout`
    );

    return response.data;
};

/**
 * Current Logged In User
 */
export const getCurrentUser = async () => {

    const response = await axiosInstance.get(
        `${AUTH_BASE_URL}/me`
    );

    return response.data;
};