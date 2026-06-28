import {
    Box,
    FormControl,
    InputLabel,
    MenuItem,
    Select
} from "@mui/material";

export default function SearchFilters() {

    return (

        <Box
            display="flex"
            gap={2}
            mb={3}
        >

            <FormControl
                sx={{ minWidth: 180 }}
            >

                <InputLabel>

                    Document Type

                </InputLabel>

                <Select
                    defaultValue=""
                >

                    <MenuItem value="">
                        All
                    </MenuItem>

                    <MenuItem value="pdf">
                        PDF
                    </MenuItem>

                    <MenuItem value="excel">
                        Excel
                    </MenuItem>

                    <MenuItem value="docx">
                        DOCX
                    </MenuItem>

                </Select>

            </FormControl>

        </Box>

    );

}