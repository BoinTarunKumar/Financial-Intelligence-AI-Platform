import { Box, Typography } from "@mui/material";

import ErrorOutlineIcon
    from "@mui/icons-material/ErrorOutline";

export default function NotFoundIllustration() {

    return (

        <Box
            textAlign="center"
            mb={4}
        >

            <ErrorOutlineIcon

                color="primary"

                sx={{
                    fontSize: 120
                }}

            />

            <Typography

                variant="h2"

                fontWeight={700}

                mt={2}

            >

                404

            </Typography>

            <Typography

                variant="h5"

                mt={2}

            >

                Page Not Found

            </Typography>

            <Typography
                color="text.secondary"
                mt={1}
            >

                The page you are looking for doesn't exist
                or has been moved.

            </Typography>

        </Box>

    );

}