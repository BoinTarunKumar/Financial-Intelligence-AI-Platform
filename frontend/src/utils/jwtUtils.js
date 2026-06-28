const TOKEN_KEY = "accessToken";

const USER_KEY = "user";

export const saveToken = (token) => {

    if (!token) return;

    localStorage.setItem(TOKEN_KEY, token);

};

export const getToken = () => {

    return localStorage.getItem(TOKEN_KEY);

};

export const removeToken = () => {

    localStorage.removeItem(TOKEN_KEY);

};

export const saveUser = (user) => {

    if (!user) return;

    localStorage.setItem(

        USER_KEY,

        JSON.stringify(user)

    );

};

export const getUser = () => {

    const user = localStorage.getItem(USER_KEY);

    return user ? JSON.parse(user) : null;

};

export const removeUser = () => {

    localStorage.removeItem(USER_KEY);

};

export const logout = () => {

    removeToken();

    removeUser();

};

export const isAuthenticated = () => {

    return !!getToken();

};

export const getAuthHeader = () => {

    const token = getToken();

    return token

        ? {

              Authorization: `Bearer ${token}`

          }

        : {};

};

export const decodeJwt = () => {

    const token = getToken();

    if (!token) return null;

    try {

        const payload = token.split(".")[1];

        const decoded = JSON.parse(

            atob(payload.replace(/-/g, "+").replace(/_/g, "/"))

        );

        return decoded;

    }

    catch (error) {

        console.error("Failed to decode JWT", error);

        return null;

    }

};

export const isTokenExpired = () => {

    const decoded = decodeJwt();

    if (!decoded || !decoded.exp) {

        return true;

    }

    const currentTime = Math.floor(Date.now() / 1000);

    return decoded.exp < currentTime;

};

export const getUsername = () => {

    const decoded = decodeJwt();

    return decoded?.sub || "";

};

export const getRoles = () => {

    const decoded = decodeJwt();

    return decoded?.roles || [];

};

export const hasRole = (role) => {

    return getRoles().includes(role);

};

export const hasAnyRole = (roles = []) => {

    const userRoles = getRoles();

    return roles.some(role => userRoles.includes(role));

};

export const getTokenExpiration = () => {

    const decoded = decodeJwt();

    if (!decoded?.exp) {

        return null;

    }

    return new Date(decoded.exp * 1000);

};

export const getRemainingTokenTime = () => {

    const decoded = decodeJwt();

    if (!decoded?.exp) {

        return 0;

    }

    return Math.max(

        decoded.exp * 1000 - Date.now(),

        0

    );

};

export const isTokenExpiringSoon = (minutes = 5) => {

    return getRemainingTokenTime() < minutes * 60 * 1000;

};

const jwtUtils = {

    saveToken,

    getToken,

    removeToken,

    saveUser,

    getUser,

    removeUser,

    logout,

    isAuthenticated,

    getAuthHeader,

    decodeJwt,

    isTokenExpired,

    getUsername,

    getRoles,

    hasRole,

    hasAnyRole,

    getTokenExpiration,

    getRemainingTokenTime,

    isTokenExpiringSoon

};

export default jwtUtils;