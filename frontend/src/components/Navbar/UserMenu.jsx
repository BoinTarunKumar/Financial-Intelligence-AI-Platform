import { useState } from "react";

import {
    Avatar,
    IconButton,
    Menu,
    MenuItem
} from "@mui/material";

import { useNavigate } from "react-router-dom";

export default function UserMenu() {

    const navigate = useNavigate();

    const [anchorEl, setAnchorEl] = useState(null);

    const open = Boolean(anchorEl);

    const handleOpen = (event) => {
        setAnchorEl(event.currentTarget);
    };

    const handleClose = () => {
        setAnchorEl(null);
    };

    const logout = () => {

        localStorage.removeItem("accessToken");
        localStorage.removeItem("refreshToken");

        navigate("/login");
    };

    return (

        <>

            <IconButton
                color="inherit"
                onClick={handleOpen}
            >

                <Avatar />

            </IconButton>

            <Menu

                anchorEl={anchorEl}

                open={open}

                onClose={handleClose}

            >

                <MenuItem
                    onClick={() => navigate("/profile")}
                >
                    Profile
                </MenuItem>

                <MenuItem
                    onClick={() => navigate("/dashboard")}
                >
                    Dashboard
                </MenuItem>

                <MenuItem
                    onClick={logout}
                >
                    Logout
                </MenuItem>

            </Menu>

        </>

    );

}