import { Container, Grid } from "@mui/material";

import DashboardHeader from "./DashboardHeader";
import DashboardStats from "./DashboardStats";
import DashboardCharts from "./DashboardCharts";
import RecentDocuments from "./RecentDocuments";
import RecentChats from "./RecentChats";
import QuickActions from "./QuickActions";

import "./Dashboard.css";

export default function Dashboard() {

    return (

        <Container maxWidth="xl">

            <DashboardHeader />

            <DashboardStats />

            <Grid container spacing={3} mt={1}>

                <Grid size={{ xs: 12, md: 8 }}>

                    <DashboardCharts />

                </Grid>

                <Grid size={{ xs: 12, md: 4 }}>

                    <QuickActions />

                </Grid>

                <Grid size={{ xs: 12, md: 6 }}>

                    <RecentDocuments />

                </Grid>

                <Grid size={{ xs: 12, md: 6 }}>

                    <RecentChats />

                </Grid>

            </Grid>

        </Container>

    );

}