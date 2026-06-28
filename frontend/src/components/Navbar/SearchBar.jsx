import { TextField } from "@mui/material";

export default function SearchBar() {

    return (

        <TextField

            placeholder="Search documents..."

            size="small"

            sx={{
                width: 300,
                backgroundColor: "white",
                borderRadius: 1,
                mr: 2
            }}

        />

    );

}