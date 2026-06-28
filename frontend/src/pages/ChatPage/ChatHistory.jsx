import {
    Card,
    CardContent,
    List,
    ListItemButton,
    Typography
} from "@mui/material";

const chats = [

    "Revenue Analysis",

    "Cash Flow Summary",

    "Balance Sheet",

    "Risk Assessment"

];

export default function ChatHistory() {

    return (

        <Card>

            <CardContent>

                <Typography
                    variant="h6"
                    mb={2}
                >

                    Previous Conversations

                </Typography>

                <List>

                    {

                        chats.map(chat => (

                            <ListItemButton
                                key={chat}
                            >

                                {chat}

                            </ListItemButton>

                        ))

                    }

                </List>

            </CardContent>

        </Card>

    );

}