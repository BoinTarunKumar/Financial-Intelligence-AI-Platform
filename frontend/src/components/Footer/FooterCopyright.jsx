import { Typography } from "@mui/material";

export default function FooterCopyright() {

    return (

        <Typography
            align="center"
            variant="body2"
            color="text.secondary"
            sx={{ mt: 1 }}
        >

            © {new Date().getFullYear()} Financial Intelligence AI Platform.
            All Rights Reserved.

        </Typography>

    );

}