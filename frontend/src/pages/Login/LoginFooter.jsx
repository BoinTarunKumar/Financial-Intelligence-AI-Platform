import { Typography } from "@mui/material";

export default function LoginFooter() {

    return (

        <Typography

            align="center"

            mt={4}

            color="text.secondary"

        >

            © {new Date().getFullYear()}

            {" "}

            Financial Intelligence AI Platform

        </Typography>

    );

}