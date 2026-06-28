import { Typography } from "@mui/material";

export default function TypingIndicator() {

    return (

        <Typography
            sx={{
                ml: 2,
                mb: 2,
                fontStyle: "italic"
            }}
        >

            AI is generating a response...

        </Typography>

    );

}