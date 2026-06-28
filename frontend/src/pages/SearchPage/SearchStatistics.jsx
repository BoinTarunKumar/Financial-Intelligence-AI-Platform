import {
    Card,
    CardContent,
    Typography
} from "@mui/material";

export default function SearchStatistics() {

    return (

        <Card>

            <CardContent>

                <Typography
                    variant="h6"
                    mb={2}
                >

                    Search Statistics

                </Typography>

                <Typography>

                    Indexed Documents : 248

                </Typography>

                <Typography>

                    Vector Embeddings : 12,840

                </Typography>

                <Typography>

                    Average Search Time : 240 ms

                </Typography>

                <Typography>

                    AI Model : text-embedding-3-small

                </Typography>

            </CardContent>

        </Card>

    );

}