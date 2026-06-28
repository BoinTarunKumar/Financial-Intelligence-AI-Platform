import { useState } from "react";
import { Box } from "@mui/material";

import UploadDropZone from "./UploadDropZone";
import UploadProgress from "./UploadProgress";
import UploadedFiles from "./UploadedFiles";

import { uploadDocument } from "../../api/documentApi";

export default function DocumentUploader() {

    const [progress, setProgress] = useState(0);
    const [files, setFiles] = useState([]);

    const handleUpload = async (file) => {

        try {

            setProgress(10);

            const response = await uploadDocument(file);

            setProgress(100);

            setFiles(prev => [...prev, response]);

        } catch (error) {

            console.error(error);

            setProgress(0);

        }

    };

    return (

        <Box>

            <UploadDropZone onUpload={handleUpload} />

            <UploadProgress progress={progress} />

            <UploadedFiles files={files} />

        </Box>

    );

}