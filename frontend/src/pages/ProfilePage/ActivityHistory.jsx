import {
    Card,
    CardContent,
    List,
    ListItem,
    Typography
} from "@mui/material";

const activities = [

    "Uploaded Annual_Report_2025.pdf",

    "Performed Semantic Search",

    "Asked AI about Revenue Forecast",

    "Downloaded Balance Sheet"

];

export default function ActivityHistory() {

    return (

        <Card>

            <CardContent>

                <Typography
                    variant="h6"
                    mb={2}
                >

                    Recent Activity

                </Typography>

                <List>

                    {

                        activities.map(item => (

                            <ListItem
                                key={item}
                            >

                                {item}

                            </ListItem>

                        ))

                    }

                </List>

            </CardContent>

        </Card>

    );

}