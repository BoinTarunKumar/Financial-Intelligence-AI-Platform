import { Box } from "@mui/material";

export default function SidebarFooter({

    children

}) {

    return (

        <Box

            sx={{

                marginTop: "auto",

                borderTop: "1px solid #ddd",

                padding: 2

            }}

        >

            {children}

        </Box>

    );

}