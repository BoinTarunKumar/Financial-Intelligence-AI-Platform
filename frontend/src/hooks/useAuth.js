import { useState, useEffect, useCallback } from "react";

import {

    getToken,

    getUser,

    saveToken,

    saveUser,

    logout,

    isAuthenticated,

    isTokenExpired,

    getUsername,

    getRoles

} from "../utils/jwtUtils";

export default function useAuth() {

    const [authenticated, setAuthenticated] = useState(false);

    const [loading, setLoading] = useState(true);

    const [user, setUser] = useState(null);

    const initializeAuth = useCallback(() => {

        const token = getToken();

        if (!token) {

            setAuthenticated(false);

            setUser(null);

            setLoading(false);

            return;

        }

        if (isTokenExpired()) {

            logout();

            setAuthenticated(false);

            setUser(null);

            setLoading(false);

            return;

        }

        const storedUser = getUser();

        const authUser = storedUser || {

            username: getUsername(),

            roles: getRoles()

        };

        setAuthenticated(true);

        setUser(authUser);

        setLoading(false);

    }, []);

    useEffect(() => {

        initializeAuth();

    }, [initializeAuth]);

    const login = (token, userInfo) => {

        saveToken(token);

        if (userInfo) {

            saveUser(userInfo);

            setUser(userInfo);

        } else {

            setUser({

                username: getUsername(),

                roles: getRoles()

            });

        }

        setAuthenticated(true);

    };

    const signOut = () => {

        logout();

        setAuthenticated(false);

        setUser(null);

    };

    const refreshAuth = () => {

        initializeAuth();

    };

    const hasRole = (role) => {

        if (!user?.roles) {

            return false;

        }

        return user.roles.includes(role);

    };

    const hasAnyRole = (roles = []) => {

        if (!user?.roles) {

            return false;

        }

        return roles.some(role => user.roles.includes(role));

    };

    return {

        authenticated,

        loading,

        user,

        token: getToken(),

        login,

        logout: signOut,

        refreshAuth,

        hasRole,

        hasAnyRole

    };

}