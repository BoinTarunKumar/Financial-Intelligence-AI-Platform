import {
    Routes,
    Route
} from "react-router-dom";

import ProtectedRoute from "../components/ProtectedRoute/ProtectedRoute";
import PublicRoute from "../components/ProtectedRoute/PublicRoute";
import RoleBasedRoute from "../components/ProtectedRoute/RoleBasedRoute";

import Login from "../pages/Login";
import Dashboard from "../pages/Dashboard";
import AdminDashboard from "../pages/AdminDashboard";
import Unauthorized from "../components/ProtectedRoute/Unauthorized";

export default function AppRoutes() {

    return (

        <Routes>

            <Route element={<PublicRoute />}>

                <Route
                    path="/login"
                    element={<Login />}
                />

            </Route>

            <Route element={<ProtectedRoute />}>

                <Route
                    path="/dashboard"
                    element={<Dashboard />}
                />

            </Route>

            <Route

                element={

                    <RoleBasedRoute
                        allowedRoles={[
                            "ROLE_ADMIN"
                        ]}
                    />

                }

            >

                <Route
                    path="/admin"
                    element={<AdminDashboard />}
                />

            </Route>

            <Route

                path="/unauthorized"

                element={<Unauthorized />}

            />

        </Routes>

    );

}