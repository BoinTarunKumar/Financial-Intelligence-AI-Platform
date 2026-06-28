import { Grid, Card, CardContent, Typography } from "@mui/material";

const stats = [

    {
        title: "Documents",
        value: 248
    },

    {
        title: "AI Chats",
        value: 1452
    },

    {
        title: "Searches",
        value: 3278
    },

    {
        title: "Users",
        value: 32
    }

];

export default function DashboardStats() {

    return (

        <Grid container spacing={3}>

            {

                stats.map((item) => (

                    <Grid
                        key={item.title}
                        size={{ xs: 12, sm: 6, md: 3 }}
                    >

                        <Card>

                            <CardContent>

                                <Typography
                                    color="text.secondary"
                                >

                                    {item.title}

                                </Typography>

                                <Typography
                                    variant="h4"
                                >

                                    {item.value}

                                </Typography>

                            </CardContent>

                        </Card>

                    </Grid>

                ))

            }

        </Grid>

    );

}