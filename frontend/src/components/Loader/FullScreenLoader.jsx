import { Box, CircularProgress, Typography } from "@mui/material";

export default function FullScreenLoader() {

    return (

        <Box

            sx={{

                position: "fixed",

                top: 0,

                left: 0,

                width: "100vw",

                height: "100vh",

                display: "flex",

                flexDirection: "column",

                justifyContent: "center",

                alignItems: "center",

                backgroundColor: "rgba(255,255,255,0.95)",

                zIndex: 9999

            }}

        >

            <CircularProgress size={70} />

            <Typography mt={3}>

                Loading...

            </Typography>

        </Box>

    );

}