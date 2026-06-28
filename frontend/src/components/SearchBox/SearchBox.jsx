import { useState } from "react";
import { Box } from "@mui/material";

import SearchInput from "./SearchInput";
import SearchFilters from "./SearchFilters";
import SearchResults from "./SearchResults";
import RecentSearches from "./RecentSearches";

import { semanticSearch } from "../../api/searchApi";

export default function SearchBox() {

    const [results, setResults] = useState([]);
    const [loading, setLoading] = useState(false);

    const handleSearch = async (query) => {

        if (!query.trim()) return;

        try {

            setLoading(true);

            const response = await semanticSearch(query);

            setResults(response.results || []);

        } catch (error) {

            console.error(error);

        } finally {

            setLoading(false);

        }

    };

    return (

        <Box>

            <SearchInput onSearch={handleSearch} />

            <SearchFilters />

            <RecentSearches />

            <SearchResults
                results={results}
                loading={loading}
            />

        </Box>

    );

}