import {

    createContext,

    useContext,

    useEffect,

    useMemo,

    useState

} from "react";

import {

    getToken,

    getUser,

    saveToken,

    saveUser,

    logout as clearAuth,

    isAuthenticated,

    isTokenExpired,

    getUsername,

    getRoles

} from "../utils/jwtUtils";

const AuthContext = createContext(null);

export function AuthProvider({ children }) {

    const [authenticated, setAuthenticated] = useState(false);

    const [loading, setLoading] = useState(true);

    const [user, setUser] = useState(null);

    useEffect(() => {

        initialize();

    }, []);

    const initialize = () => {

        const token = getToken();

        if (!token) {

            setAuthenticated(false);

            setUser(null);

            setLoading(false);

            return;

        }

        if (isTokenExpired()) {

            clearAuth();

            setAuthenticated(false);

            setUser(null);

            setLoading(false);

            return;

        }

        const storedUser = getUser();

        if (storedUser) {

            setUser(storedUser);

        }

        else {

            setUser({

                username: getUsername(),

                roles: getRoles()

            });

        }

        setAuthenticated(true);

        setLoading(false);

    };

    const login = (token, userInfo) => {

        saveToken(token);

        if (userInfo) {

            saveUser(userInfo);

            setUser(userInfo);

        }

        else {

            setUser({

                username: getUsername(),

                roles: getRoles()

            });

        }

        setAuthenticated(true);

    };

    const logout = () => {

        clearAuth();

        setAuthenticated(false);

        setUser(null);

    };

    const refreshUser = () => {

        initialize();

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

        return roles.some(role =>

            user.roles.includes(role)

        );

    };

    const value = useMemo(() => ({

        authenticated,

        loading,

        user,

        token: getToken(),

        login,

        logout,

        refreshUser,

        hasRole,

        hasAnyRole,

        isAuthenticated

    }), [

        authenticated,

        loading,

        user

    ]);

    return (

        <AuthContext.Provider value={value}>

            {children}

        </AuthContext.Provider>

    );

}

export function useAuth() {

    const context = useContext(AuthContext);

    if (!context) {

        throw new Error(

            "useAuth must be used within AuthProvider."

        );

    }

    return context;

}

export default AuthContext;