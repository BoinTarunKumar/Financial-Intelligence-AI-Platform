import { Box, Button, Typography } from "@mui/material";
import { useNavigate } from "react-router-dom";

export default function Unauthorized() {

    const navigate = useNavigate();

    return (

        <Box

            sx={{

                display: "flex",

                flexDirection: "column",

                justifyContent: "center",

                alignItems: "center",

                minHeight: "80vh"

            }}

        >

            <Typography
                variant="h3"
                gutterBottom
            >

                403

            </Typography>

            <Typography
                variant="h5"
                gutterBottom
            >

                Unauthorized Access

            </Typography>

            <Typography
                color="text.secondary"
                mb={3}
            >

                You do not have permission to view this page.

            </Typography>

            <Button

                variant="contained"

                onClick={() =>
                    navigate("/dashboard")
                }

            >

                Go to Dashboard

            </Button>

        </Box>

    );

}