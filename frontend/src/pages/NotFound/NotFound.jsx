import { Box, Paper } from "@mui/material";

import NotFoundIllustration from "./NotFoundIllustration";
import NotFoundActions from "./NotFoundActions";

import "./NotFound.css";

export default function NotFound() {

    return (

        <Box className="notfound-page">

            <Paper
                elevation={5}
                className="notfound-card"
            >

                <NotFoundIllustration />

                <NotFoundActions />

            </Paper>

        </Box>

    );

}