import {

    Card,

    CardContent,

    Typography

} from "@mui/material";

export default function FilePreview({

    file

}) {

    return (

        <Card sx={{ mb: 2 }}>

            <CardContent>

                <Typography variant="h6">

                    {file.fileName}

                </Typography>

                <Typography>

                    Status : {file.status}

                </Typography>

                <Typography>

                    Uploaded At : {file.uploadedAt}

                </Typography>

            </CardContent>

        </Card>

    );

}