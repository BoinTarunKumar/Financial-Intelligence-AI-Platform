import { useState } from "react";
import { Box, Paper } from "@mui/material";

import ChatHeader from "./ChatHeader";
import ChatMessages from "./ChatMessages";
import ChatInput from "./ChatInput";

import { askQuestion } from "../../api/chatApi";

export default function ChatWindow() {

    const [messages, setMessages] = useState([]);

    const [loading, setLoading] = useState(false);

    const handleSend = async (question) => {

        if (!question.trim()) return;

        const userMessage = {
            sender: "USER",
            message: question
        };

        setMessages(prev => [...prev, userMessage]);

        try {

            setLoading(true);

            const response = await askQuestion(question);

            const aiMessage = {
                sender: "AI",
                message: response.answer
            };

            setMessages(prev => [...prev, aiMessage]);

        } catch (error) {

            setMessages(prev => [

                ...prev,

                {
                    sender: "AI",
                    message: "Unable to process your request."
                }

            ]);

        } finally {

            setLoading(false);

        }

    };

    return (

        <Paper
            elevation={3}
            sx={{
                display: "flex",
                flexDirection: "column",
                height: "80vh"
            }}
        >

            <ChatHeader />

            <Box
                sx={{
                    flex: 1,
                    overflowY: "auto",
                    p: 2
                }}
            >

                <ChatMessages
                    messages={messages}
                    loading={loading}
                />

            </Box>

            <ChatInput
                onSend={handleSend}
            />

        </Paper>

    );

}