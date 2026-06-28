import { Box, Paper, Typography } from "@mui/material";

export default function ChatMessage({

    message

}) {

    const isUser = message.sender === "USER";

    return (

        <Box

            display="flex"

            justifyContent={

                isUser

                    ? "flex-end"

                    : "flex-start"

            }

            mb={2}

        >

            <Paper

                sx={{

                    p: 2,

                    maxWidth: "70%",

                    backgroundColor:

                        isUser

                            ? "#1976d2"

                            : "#eeeeee",

                    color:

                        isUser

                            ? "white"

                            : "black"

                }}

            >

                <Typography>

                    {message.message}

                </Typography>

            </Paper>

        </Box>

    );

}