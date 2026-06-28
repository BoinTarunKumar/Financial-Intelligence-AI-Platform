import {
    Card,
    CardContent,
    List,
    ListItem,
    Typography
} from "@mui/material";

const docs = [

    "Q1_Report.pdf",

    "BalanceSheet.xlsx",

    "RiskAnalysis.docx"

];

export default function RecentDocuments() {

    return (

        <Card>

            <CardContent>

                <Typography
                    variant="h6"
                >

                    Recent Documents

                </Typography>

                <List>

                    {

                        docs.map(doc => (

                            <ListItem
                                key={doc}
                            >

                                {doc}

                            </ListItem>

                        ))

                    }

                </List>

            </CardContent>

        </Card>

    );

}