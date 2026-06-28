import { useState } from "react";

import {
    Box,
    IconButton,
    TextField
} from "@mui/material";

import SearchIcon from "@mui/icons-material/Search";

export default function SearchInput({

    onSearch

}) {

    const [query, setQuery] = useState("");

    const search = () => {

        if (!query.trim()) return;

        onSearch(query);

    };

    return (

        <Box

            display="flex"

            gap={2}

            mb={2}

        >

            <TextField

                fullWidth

                placeholder="Search financial documents..."

                value={query}

                onChange={(e) =>
                    setQuery(e.target.value)
                }

                onKeyDown={(e) => {

                    if (e.key === "Enter") {

                        search();

                    }

                }}

            />

            <IconButton

                color="primary"

                onClick={search}

            >

                <SearchIcon />

            </IconButton>

        </Box>

    );

}