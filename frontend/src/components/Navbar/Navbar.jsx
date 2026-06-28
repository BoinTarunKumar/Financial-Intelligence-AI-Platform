import { AppBar, Toolbar, Typography, Box } from "@mui/material";
import Logo from "./Logo";
import SearchBar from "./SearchBar";
import NotificationMenu from "./NotificationMenu";
import UserMenu from "./UserMenu";

export default function Navbar() {

    return (

        <AppBar position="sticky">

            <Toolbar>

                <Logo />

                <Typography
                    variant="h6"
                    sx={{ ml: 2, fontWeight: 600 }}
                >
                    Financial Intelligence AI
                </Typography>

                <Box sx={{ flexGrow: 1 }} />

                <SearchBar />

                <NotificationMenu />

                <UserMenu />

            </Toolbar>

        </AppBar>

    );

}