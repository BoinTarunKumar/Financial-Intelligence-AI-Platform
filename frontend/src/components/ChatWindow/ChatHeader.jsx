import { Box, Typography } from "@mui/material";
import SmartToyIcon from "@mui/icons-material/SmartToy";

export default function ChatHeader() {

    return (

        <Box

            sx={{
                display: "flex",
                alignItems: "center",
                p: 2,
                borderBottom: "1px solid #ddd"
            }}

        >

            <SmartToyIcon />

            <Typography
                variant="h6"
                sx={{ ml: 1 }}
            >

                Financial AI Assistant

            </Typography>

        </Box>

    );

}