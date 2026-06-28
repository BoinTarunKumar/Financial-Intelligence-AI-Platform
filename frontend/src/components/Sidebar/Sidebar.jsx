import { Drawer, List } from "@mui/material";

import SidebarHeader from "./SidebarHeader";
import SidebarFooter from "./SidebarFooter";
import SidebarItem from "./SidebarItem";

import DashboardIcon from "@mui/icons-material/Dashboard";
import UploadFileIcon from "@mui/icons-material/UploadFile";
import SearchIcon from "@mui/icons-material/Search";
import SmartToyIcon from "@mui/icons-material/SmartToy";
import PersonIcon from "@mui/icons-material/Person";
import LogoutIcon from "@mui/icons-material/Logout";

const menuItems = [

    {
        label: "Dashboard",
        path: "/dashboard",
        icon: <DashboardIcon />
    },

    {
        label: "Upload Document",
        path: "/upload",
        icon: <UploadFileIcon />
    },

    {
        label: "Semantic Search",
        path: "/search",
        icon: <SearchIcon />
    },

    {
        label: "AI Assistant",
        path: "/chat",
        icon: <SmartToyIcon />
    },

    {
        label: "Profile",
        path: "/profile",
        icon: <PersonIcon />
    }

];

export default function Sidebar() {

    return (

        <Drawer
            variant="permanent"
            sx={{
                width: 250,
                flexShrink: 0,

                "& .MuiDrawer-paper": {
                    width: 250,
                    boxSizing: "border-box"
                }
            }}
        >

            <SidebarHeader />

            <List>

                {

                    menuItems.map(item => (

                        <SidebarItem

                            key={item.path}

                            item={item}

                        />

                    ))

                }

            </List>

            <SidebarFooter>

                <SidebarItem

                    item={{
                        label: "Logout",
                        path: "/login",
                        icon: <LogoutIcon />
                    }}

                    logout={true}

                />

            </SidebarFooter>

        </Drawer>

    );

}