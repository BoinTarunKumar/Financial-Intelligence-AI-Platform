import {

    Box,

    Button

} from "@mui/material";

import RefreshIcon from "@mui/icons-material/Refresh";

export default function HeaderActions() {

    return (

        <Box

            display="flex"

            justifyContent="flex-end"

            gap={2}

            mt={2}

        >

            <Button

                variant="outlined"

                startIcon={<RefreshIcon />}

            >

                Refresh

            </Button>

        </Box>

    );

}