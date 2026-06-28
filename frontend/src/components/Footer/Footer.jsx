import { Box, Divider } from "@mui/material";

import FooterLinks from "./FooterLinks";
import FooterCopyright from "./FooterCopyright";
import FooterSocial from "./FooterSocial";
import FooterVersion from "./FooterVersion";

export default function Footer() {

    return (

        <Box
            component="footer"
            sx={{
                mt: 5,
                py: 3,
                px: 4,
                borderTop: "1px solid #e0e0e0",
                backgroundColor: "#fafafa"
            }}
        >

            <FooterLinks />

            <Divider sx={{ my: 2 }} />

            <FooterSocial />

            <Divider sx={{ my: 2 }} />

            <FooterVersion />

            <FooterCopyright />

        </Box>

    );

}