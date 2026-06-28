import {
    Card,
    CardContent,
    List,
    ListItem,
    Typography
} from "@mui/material";

const chats = [

    "Revenue Prediction",

    "Annual Financial Summary",

    "Cash Flow Analysis"

];

export default function RecentChats() {

    return (

        <Card>

            <CardContent>

                <Typography
                    variant="h6"
                >

                    Recent AI Chats

                </Typography>

                <List>

                    {

                        chats.map(chat => (

                            <ListItem
                                key={chat}
                            >

                                {chat}

                            </ListItem>

                        ))

                    }

                </List>

            </CardContent>

        </Card>

    );

}