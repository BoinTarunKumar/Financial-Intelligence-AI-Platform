import {

    Box,

    LinearProgress,

    Typography

} from "@mui/material";

export default function UploadProgress({

    progress

}) {

    if (progress === 0) {

        return null;

    }

    return (

        <Box mb={3}>

            <Typography>

                Upload Progress

            </Typography>

            <LinearProgress

                variant="determinate"

                value={progress}

            />

        </Box>

    );

}