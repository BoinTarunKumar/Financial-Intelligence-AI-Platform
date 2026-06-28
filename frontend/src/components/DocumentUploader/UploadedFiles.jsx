import { Typography } from "@mui/material";

import FilePreview from "./FilePreview";

export default function UploadedFiles({

    files

}) {

    return (

        <>

            <Typography

                variant="h6"

                mb={2}

            >

                Uploaded Documents

            </Typography>

            {

                files.map((file, index) => (

                    <FilePreview

                        key={index}

                        file={file}

                    />

                ))

            }

        </>

    );

}