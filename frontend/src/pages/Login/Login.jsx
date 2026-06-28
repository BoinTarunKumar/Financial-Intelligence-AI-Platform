import { Box, Grid, Paper } from "@mui/material";

import LoginBanner from "./LoginBanner";
import LoginForm from "./LoginForm";
import LoginFooter from "./LoginFooter";

import "./Login.css";

export default function Login() {

    return (

        <Box className="login-page">

            <Paper
                elevation={6}
                className="login-container"
            >

                <Grid container>

                    <Grid
                        size={{ xs: 12, md: 6 }}
                    >

                        <LoginBanner />

                    </Grid>

                    <Grid
                        size={{ xs: 12, md: 6 }}
                    >

                        <LoginForm />

                    </Grid>

                </Grid>

            </Paper>

            <LoginFooter />

        </Box>

    );

}