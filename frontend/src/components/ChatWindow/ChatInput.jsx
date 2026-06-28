import { useState } from "react";

import {
    Box,
    IconButton,
    TextField
} from "@mui/material";

import SendIcon from "@mui/icons-material/Send";

export default function ChatInput({

    onSend

}) {

    const [question, setQuestion] = useState("");

    const handleSend = () => {

        if (!question.trim()) return;

        onSend(question);

        setQuestion("");

    };

    return (

        <Box

            display="flex"

            p={2}

            gap={2}

        >

            <TextField

                fullWidth

                placeholder="Ask about financial documents..."

                value={question}

                onChange={(e) =>

                    setQuestion(e.target.value)

                }

                onKeyDown={(e) => {

                    if (e.key === "Enter") {

                        handleSend();

                    }

                }}

            />

            <IconButton

                color="primary"

                onClick={handleSend}

            >

                <SendIcon />

            </IconButton>

        </Box>

    );

}