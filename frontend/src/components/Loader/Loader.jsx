import { Box, CircularProgress } from "@mui/material";

export default function Loader({

    size = 50

}) {

    return (

        <Box
            display="flex"
            justifyContent="center"
            alignItems="center"
            p={3}
        >

            <CircularProgress
                size={size}
            />

        </Box>

    );

}