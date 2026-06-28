import {
    Card,
    CardContent,
    Chip,
    Divider,
    Typography
} from "@mui/material";

const results = [

    {

        fileName: "Annual_Report_2025.pdf",

        score: 0.97,

        content:
            "Revenue increased by 18% compared to previous year..."

    },

    {

        fileName: "Balance_Sheet.xlsx",

        score: 0.93,

        content:
            "Total liabilities decreased during Q4..."

    }

];

export default function SearchResultList() {

    return (

        <>

            {

                results.map((item) => (

                    <Card

                        key={item.fileName}

                        sx={{ mt: 3 }}

                    >

                        <CardContent>

                            <Typography
                                variant="h6"
                            >

                                {item.fileName}

                            </Typography>

                            <Chip

                                label={`Similarity : ${item.score}`}

                                color="primary"

                                sx={{ my: 2 }}

                            />

                            <Typography>

                                {item.content}

                            </Typography>

                            <Divider sx={{ mt: 2 }} />

                        </CardContent>

                    </Card>

                ))

            }

        </>

    );

}