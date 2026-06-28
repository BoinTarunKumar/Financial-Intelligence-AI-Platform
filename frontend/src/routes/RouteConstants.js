/*
==========================================
Public Routes
==========================================
*/

export const PUBLIC_ROUTES = {

    LOGIN: "/",

    UNAUTHORIZED: "/unauthorized"

};

/*
==========================================
Protected Routes
==========================================
*/

export const PRIVATE_ROUTES = {

    DASHBOARD: "/dashboard",

    UPLOAD: "/upload",

    SEARCH: "/search",

    CHAT: "/chat",

    DOCUMENTS: "/documents",

    DOCUMENT_DETAILS: "/documents/:id",

    PROFILE: "/profile",

    SETTINGS: "/settings"

};

/*
==========================================
Admin Routes
==========================================
*/

export const ADMIN_ROUTES = {

    USERS: "/admin/users",

    DOCUMENTS: "/admin/documents",

    ANALYTICS: "/admin/analytics",

    AUDIT_LOGS: "/admin/audit-logs"

};

/*
==========================================
API Endpoints
==========================================
*/

export const API_ROUTES = {

    AUTH: "/auth",

    LOGIN: "/auth/login",

    LOGOUT: "/auth/logout",

    REFRESH_TOKEN: "/auth/refresh",

    USERS: "/users",

    DOCUMENTS: "/documents",

    DOCUMENT_UPLOAD: "/documents/upload",

    DOCUMENT_DOWNLOAD: "/documents/download",

    SEARCH: "/search",

    CHAT: "/chat",

    DASHBOARD: "/dashboard"

};

/*
==========================================
Fallback Route
==========================================
*/

export const FALLBACK_ROUTE = "*";

/*

/*
==========================================
Navigation Menu
==========================================
*/

export const NAVIGATION_ROUTES = [

    {

        label: "Dashboard",

        path: PRIVATE_ROUTES.DASHBOARD,

        icon: "Dashboard"

    },

    {

        label: "Upload Documents",

        path: PRIVATE_ROUTES.UPLOAD,

        icon: "Upload"

    },

    {

        label: "Semantic Search",

        path: PRIVATE_ROUTES.SEARCH,

        icon: "Search"

    },

    {

        label: "AI Chat",

        path: PRIVATE_ROUTES.CHAT,

        icon: "Chat"

    }

];

/*
==========================================
Breadcrumb Labels
==========================================
*/

export const BREADCRUMB_LABELS = {

    "/dashboard": "Dashboard",

    "/upload": "Upload Documents",

    "/search": "Semantic Search",

    "/chat": "AI Assistant",

    "/documents": "Documents",

    "/profile": "Profile",

    "/settings": "Settings"

};

/*
==========================================
Export Default
==========================================
*/

const RouteConstants = {

    PUBLIC_ROUTES,

    PRIVATE_ROUTES,

    ADMIN_ROUTES,

    API_ROUTES,

    NAVIGATION_ROUTES,

    BREADCRUMB_LABELS

};

export default RouteConstants;