import { Container, Grid } from "@mui/material";

import ChatHeader from "./ChatHeader";
import ChatHistory from "./ChatHistory";
import ChatConversation from "./ChatConversation";
import ChatInformation from "./ChatInformation";

import "./ChatPage.css";

export default function ChatPage() {

    return (

        <Container maxWidth="xl">

            <ChatHeader />

            <Grid container spacing={3}>

                <Grid
                    size={{ xs: 12, md: 3 }}
                >

                    <ChatHistory />

                </Grid>

                <Grid
                    size={{ xs: 12, md: 6 }}
                >

                    <ChatConversation />

                </Grid>

                <Grid
                    size={{ xs: 12, md: 3 }}
                >

                    <ChatInformation />

                </Grid>

            </Grid>

        </Container>

    );

}