import {
    ListItem,
    ListItemButton,
    ListItemIcon,
    ListItemText
} from "@mui/material";

import { useNavigate } from "react-router-dom";

export default function SidebarItem({

    item,
    logout

}) {

    const navigate = useNavigate();

    const handleClick = () => {

        if (logout) {

            localStorage.removeItem("accessToken");
            localStorage.removeItem("refreshToken");

        }

        navigate(item.path);

    };

    return (

        <ListItem disablePadding>

            <ListItemButton
                onClick={handleClick}
            >

                <ListItemIcon>

                    {item.icon}

                </ListItemIcon>

                <ListItemText
                    primary={item.label}
                />

            </ListItemButton>

        </ListItem>

    );

}