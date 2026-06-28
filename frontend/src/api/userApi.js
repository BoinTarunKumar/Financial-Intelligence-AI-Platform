import axiosInstance from "./axiosConfig";

/**
 * Get Logged-in User Profile
 */
export const getUserProfile = async () => {

    const response = await axiosInstance.get(
        "/users/profile"
    );

    return response.data;
};

/**
 * Update User Profile
 */
export const updateUserProfile = async (payload) => {

    const response = await axiosInstance.put(
        "/users/profile",
        payload
    );

    return response.data;
};

/**
 * Change Password
 */
export const changePassword = async (payload) => {

    const response = await axiosInstance.put(
        "/users/change-password",
        payload
    );

    return response.data;
};

/**
 * Get User Dashboard Statistics
 */
export const getDashboardStatistics = async () => {

    const response = await axiosInstance.get(
        "/users/dashboard"
    );

    return response.data;
};

/**
 * Get User Activity
 */
export const getUserActivity = async () => {

    const response = await axiosInstance.get(
        "/users/activity"
    );

    return response.data;
};

/**
 * Delete User Account
 */
export const deleteUserAccount = async () => {

    const response = await axiosInstance.delete(
        "/users/profile"
    );

    return response.data;
};