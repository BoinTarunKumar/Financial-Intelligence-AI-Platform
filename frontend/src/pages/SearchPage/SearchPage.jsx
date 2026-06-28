import { Container, Grid } from "@mui/material";

import SearchHeader from "./SearchHeader";
import SearchPanel from "./SearchPanel";
import SearchResultList from "./SearchResultList";
import SearchStatistics from "./SearchStatistics";

import "./SearchPage.css";

export default function SearchPage() {

    return (

        <Container maxWidth="xl">

            <SearchHeader />

            <Grid container spacing={3}>

                <Grid size={{ xs: 12, md: 3 }}>

                    <SearchStatistics />

                </Grid>

                <Grid size={{ xs: 12, md: 9 }}>

                    <SearchPanel />

                    <SearchResultList />

                </Grid>

            </Grid>

        </Container>

    );

}