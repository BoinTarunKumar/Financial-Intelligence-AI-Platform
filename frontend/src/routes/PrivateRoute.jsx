import React from "react";

import {

    Navigate,

    Outlet,

    useLocation

} from "react-router-dom";

import {

    Box,

    CircularProgress,

    Typography

} from "@mui/material";

import {

    useAuth

} from "../context/AuthContext";

export default function PrivateRoute() {

    const {

        authenticated,

        loading

    } = useAuth();

    const location = useLocation();

    if (loading) {

        return (

            <Box

                display="flex"

                flexDirection="column"

                justifyContent="center"

                alignItems="center"

                height="100vh"

                gap={2}

            >

                <CircularProgress size={45} />

                <Typography

                    variant="body1"

                    color="text.secondary"

                >

                    Verifying your session...

                </Typography>

            </Box>

        );

    }

    if (!authenticated) {

        return (

            <Navigate

                to="/"

                replace

                state={{

                    from: location

                }}

            />

        );

    }

    return <Outlet />;

}