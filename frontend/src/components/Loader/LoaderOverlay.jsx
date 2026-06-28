import { Box, CircularProgress } from "@mui/material";

export default function LoaderOverlay() {

    return (

        <Box

            sx={{

                position: "absolute",

                inset: 0,

                display: "flex",

                justifyContent: "center",

                alignItems: "center",

                backgroundColor: "rgba(255,255,255,0.6)",

                zIndex: 1000

            }}

        >

            <CircularProgress />

        </Box>

    );

}