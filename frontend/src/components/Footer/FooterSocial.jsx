import { Stack, IconButton } from "@mui/material";

import GitHubIcon from "@mui/icons-material/GitHub";
import LinkedInIcon from "@mui/icons-material/LinkedIn";
import LanguageIcon from "@mui/icons-material/Language";

export default function FooterSocial() {

    return (

        <Stack
            direction="row"
            spacing={2}
            justifyContent="center"
        >

            <IconButton>

                <GitHubIcon />

            </IconButton>

            <IconButton>

                <LinkedInIcon />

            </IconButton>

            <IconButton>

                <LanguageIcon />

            </IconButton>

        </Stack>

    );

}