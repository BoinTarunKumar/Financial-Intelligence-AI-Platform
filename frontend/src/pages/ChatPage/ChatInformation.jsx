import {
    Card,
    CardContent,
    Divider,
    Typography
} from "@mui/material";

export default function ChatInformation() {

    return (

        <Card>

            <CardContent>

                <Typography
                    variant="h6"
                >

                    AI Information

                </Typography>

                <Divider sx={{ my: 2 }} />

                <Typography>

                    Model:
                    GPT-4.1 / GPT-5

                </Typography>

                <Typography>

                    Retrieval:
                    Spring AI + pgvector

                </Typography>

                <Typography>

                    Embedding:
                    text-embedding-3-small

                </Typography>

                <Typography>

                    Context:
                    Top 5 Similar Chunks

                </Typography>

                <Typography>

                    Temperature:
                    0.2

                </Typography>

            </CardContent>

        </Card>

    );

}