import { Container, Grid } from "@mui/material";

import UploadHeader from "./UploadHeader";
import UploadArea from "./UploadArea";
import UploadHistory from "./UploadHistory";
import UploadInstructions from "./UploadInstructions";

import "./UploadPage.css";

export default function UploadPage() {

    return (

        <Container maxWidth="xl">

            <UploadHeader />

            <Grid container spacing={3}>

                <Grid size={{ xs: 12, md: 8 }}>

                    <UploadArea />

                </Grid>

                <Grid size={{ xs: 12, md: 4 }}>

                    <UploadInstructions />

                </Grid>

                <Grid size={{ xs: 12 }}>

                    <UploadHistory />

                </Grid>

            </Grid>

        </Container>

    );

}