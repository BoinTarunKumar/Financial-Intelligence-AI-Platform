import { Box, CircularProgress } from "@mui/material";

export default function PageLoader() {

    return (

        <Box

            sx={{

                height: "70vh",

                display: "flex",

                justifyContent: "center",

                alignItems: "center"

            }}

        >

            <CircularProgress />

        </Box>

    );

}