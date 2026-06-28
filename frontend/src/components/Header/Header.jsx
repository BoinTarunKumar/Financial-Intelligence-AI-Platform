import { Box, Divider } from "@mui/material";

import HeaderTitle from "./HeaderTitle";
import Breadcrumbs from "./Breadcrumbs";
import HeaderActions from "./HeaderActions";

export default function Header({

    title,

    breadcrumbs = []

}) {

    return (

        <Box
            sx={{
                backgroundColor: "#ffffff",
                p: 3,
                borderRadius: 2,
                mb: 3
            }}
        >

            <Breadcrumbs
                items={breadcrumbs}
            />

            <HeaderTitle
                title={title}
            />

            <HeaderActions />

            <Divider sx={{ mt: 2 }} />

        </Box>

    );

}