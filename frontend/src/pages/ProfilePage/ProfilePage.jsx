import { Container, Grid } from "@mui/material";

import ProfileHeader from "./ProfileHeader";
import ProfileCard from "./ProfileCard";
import AccountSettings from "./AccountSettings";
import ActivityHistory from "./ActivityHistory";
import SecuritySettings from "./SecuritySettings";

import "./ProfilePage.css";

export default function ProfilePage() {

    return (

        <Container maxWidth="xl">

            <ProfileHeader />

            <Grid container spacing={3}>

                <Grid size={{ xs: 12, md: 4 }}>

                    <ProfileCard />

                </Grid>

                <Grid size={{ xs: 12, md: 8 }}>

                    <AccountSettings />

                </Grid>

                <Grid size={{ xs: 12, md: 6 }}>

                    <ActivityHistory />

                </Grid>

                <Grid size={{ xs: 12, md: 6 }}>

                    <SecuritySettings />

                </Grid>

            </Grid>

        </Container>

    );

}