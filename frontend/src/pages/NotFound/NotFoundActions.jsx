import {
    Box,
    Button
} from "@mui/material";

import HomeIcon
    from "@mui/icons-material/Home";

import ArrowBackIcon
    from "@mui/icons-material/ArrowBack";

import { useNavigate } from "react-router-dom";

export default function NotFoundActions() {

    const navigate = useNavigate();

    return (

        <Box

            display="flex"

            justifyContent="center"

            gap={2}

        >

            <Button

                variant="contained"

                startIcon={<HomeIcon />}

                onClick={() =>
                    navigate("/dashboard")
                }

            >

                Dashboard

            </Button>

            <Button

                variant="outlined"

                startIcon={<ArrowBackIcon />}

                onClick={() =>
                    navigate(-1)
                }

            >

                Go Back

            </Button>

        </Box>

    );

}