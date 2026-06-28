import { Box, Typography } from "@mui/material";

export default function LoginBanner() {

    return (

        <Box className="login-banner">

            <img

                src="/logo.png"

                alt="Financial AI"

                width="120"

            />

            <Typography

                variant="h3"

                mt={3}

            >

                Financial Intelligence AI

            </Typography>

            <Typography
                mt={2}
            >

                Enterprise RAG Platform

            </Typography>

            <Typography>

                Spring Boot • Spring AI • Kafka

            </Typography>

            <Typography>

                PostgreSQL • Redis • React

            </Typography>

        </Box>

    );

}