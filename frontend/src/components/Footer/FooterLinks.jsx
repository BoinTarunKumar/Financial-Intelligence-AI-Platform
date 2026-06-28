import { Stack, Link } from "@mui/material";

export default function FooterLinks() {

    return (

        <Stack
            direction="row"
            spacing={3}
            justifyContent="center"
        >

            <Link href="/dashboard" underline="hover">
                Dashboard
            </Link>

            <Link href="/search" underline="hover">
                Search
            </Link>

            <Link href="/chat" underline="hover">
                AI Assistant
            </Link>

            <Link href="/profile" underline="hover">
                Profile
            </Link>

        </Stack>

    );

}