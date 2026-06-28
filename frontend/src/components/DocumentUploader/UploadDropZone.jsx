import { Box, Button, Typography } from "@mui/material";

export default function UploadDropZone({

    onUpload

}) {

    const handleFile = (event) => {

        const file = event.target.files[0];

        if (!file) return;

        onUpload(file);

    };

    return (

        <Box

            sx={{

                border: "2px dashed #1976d2",

                borderRadius: 2,

                p: 5,

                textAlign: "center",

                mb: 3

            }}

        >

            <Typography variant="h6">

                Drag & Drop Financial Documents

            </Typography>

            <Typography mb={2}>

                or

            </Typography>

            <Button

                variant="contained"

                component="label"

            >

                Choose File

                <input

                    hidden

                    type="file"

                    accept=".pdf,.doc,.docx,.txt,.xlsx"

                    onChange={handleFile}

                />

            </Button>

        </Box>

    );

}