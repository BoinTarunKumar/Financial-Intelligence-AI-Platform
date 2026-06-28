import {
    Card,
    CardContent,
    List,
    ListItem,
    Typography
} from "@mui/material";

export default function UploadInstructions() {

    return (

        <Card>

            <CardContent>

                <Typography
                    variant="h6"
                    mb={2}
                >

                    Supported Files

                </Typography>

                <List>

                    <ListItem>
                        PDF (.pdf)
                    </ListItem>

                    <ListItem>
                        Word (.docx)
                    </ListItem>

                    <ListItem>
                        Excel (.xlsx)
                    </ListItem>

                    <ListItem>
                        Text (.txt)
                    </ListItem>

                </List>

                <Typography
                    mt={2}
                    color="text.secondary"
                >

                    Uploaded files are processed asynchronously using Kafka.
                    After text extraction, embeddings are generated using
                    Spring AI and stored in PostgreSQL (pgvector) for semantic
                    search.

                </Typography>

            </CardContent>

        </Card>

    );

}