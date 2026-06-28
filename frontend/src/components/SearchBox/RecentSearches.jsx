import {

    Chip,

    Stack,

    Typography

} from "@mui/material";

const recent = [

    "Revenue Growth",

    "Balance Sheet",

    "Risk Assessment",

    "Financial Forecast"

];

export default function RecentSearches() {

    return (

        <>

            <Typography
                mb={1}
            >

                Recent Searches

            </Typography>

            <Stack

                direction="row"

                spacing={1}

                mb={3}

            >

                {

                    recent.map(search => (

                        <Chip

                            key={search}

                            label={search}

                        />

                    ))

                }

            </Stack>

        </>

    );

}