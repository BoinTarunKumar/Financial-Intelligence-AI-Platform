import {
    Button,
    Card,
    CardContent,
    Stack,
    Typography
} from "@mui/material";

import { useNavigate } from "react-router-dom";

export default function QuickActions() {

    const navigate = useNavigate();

    return (

        <Card>

            <CardContent>

                <Typography
                    variant="h6"
                    mb={2}
                >

                    Quick Actions

                </Typography>

                <Stack spacing={2}>

                    <Button
                        variant="contained"
                        onClick={() =>
                            navigate("/upload")
                        }
                    >

                        Upload Document

                    </Button>

                    <Button
                        variant="contained"
                        onClick={() =>
                            navigate("/search")
                        }
                    >

                        Semantic Search

                    </Button>

                    <Button
                        variant="contained"
                        onClick={() =>
                            navigate("/chat")
                        }
                    >

                        AI Assistant

                    </Button>

                </Stack>

            </CardContent>

        </Card>

    );

}