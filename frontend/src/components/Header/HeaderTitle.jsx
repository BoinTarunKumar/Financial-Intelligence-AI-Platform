import { Typography } from "@mui/material";

export default function HeaderTitle({

    title

}) {

    return (

        <Typography

            variant="h4"

            fontWeight={600}

            mt={1}

        >

            {title}

        </Typography>

    );

}