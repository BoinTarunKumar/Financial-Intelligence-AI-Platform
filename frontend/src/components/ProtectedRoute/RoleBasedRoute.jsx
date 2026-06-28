import { Navigate, Outlet } from "react-router-dom";

/**
 * Example:
 *
 * <Route
 *   element={
 *      <RoleBasedRoute
 *          allowedRoles={["ROLE_ADMIN"]}
 *      />
 *   }
 * >
 */

export default function RoleBasedRoute({

    allowedRoles = []

}) {

    const token = localStorage.getItem("accessToken");

    const user = JSON.parse(
        localStorage.getItem("user")
    );

    if (!token) {

        return (
            <Navigate
                to="/login"
                replace
            />
        );

    }

    const hasAccess =

        user?.roles?.some(role =>
            allowedRoles.includes(role)
        );

    if (!hasAccess) {

        return (
            <Navigate
                to="/unauthorized"
                replace
            />
        );

    }

    return <Outlet />;

}