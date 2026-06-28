import { useState } from "react";
import { useNavigate } from "react-router-dom";

import {

    Box,
    Button,
    TextField,
    Typography,
    Alert

} from "@mui/material";

import { login } from "../../api/authApi";

export default function LoginForm() {

    const navigate = useNavigate();

    const [email, setEmail] = useState("");

    const [password, setPassword] = useState("");

    const [error, setError] = useState("");

    const submit = async (event) => {

        event.preventDefault();

        try {

            const response = await login({

                email,

                password

            });

            localStorage.setItem(
                "accessToken",
                response.accessToken
            );

            localStorage.setItem(
                "refreshToken",
                response.refreshToken
            );

            localStorage.setItem(
                "user",
                JSON.stringify(response.user)
            );

            navigate("/dashboard");

        } catch (err) {

            setError(

                err.response?.data?.message ||

                "Login failed."

            );

        }

    };

    return (

        <Box
            p={5}
            component="form"
            onSubmit={submit}
        >

            <Typography
                variant="h4"
                mb={4}
            >

                Welcome Back

            </Typography>

            {

                error && (

                    <Alert
                        severity="error"
                        sx={{ mb: 3 }}
                    >

                        {error}

                    </Alert>

                )

            }

            <TextField

                fullWidth

                label="Email"

                margin="normal"

                value={email}

                onChange={(e) =>
                    setEmail(e.target.value)
                }

            />

            <TextField

                fullWidth

                type="password"

                label="Password"

                margin="normal"

                value={password}

                onChange={(e) =>
                    setPassword(e.target.value)
                }

            />

            <Button

                fullWidth

                variant="contained"

                sx={{ mt: 3 }}

                type="submit"

            >

                Login

            </Button>

        </Box>

    );

}