import { Box, Typography } from "@mui/material";

export default function SidebarHeader() {

    return (

        <Box

            sx={{

                p: 3,

                textAlign: "center",

                borderBottom: "1px solid #ddd"

            }}

        >

            <img

                src="/logo.png"

                alt="Financial AI"

                width="60"

            />

            <Typography

                variant="h6"

                sx={{ mt: 1 }}

            >

                Financial AI

            </Typography>

        </Box>

    );

}