import {
    Avatar,
    Card,
    CardContent,
    Chip,
    Stack,
    Typography
} from "@mui/material";

export default function ProfileCard() {

    const user = JSON.parse(
        localStorage.getItem("user")
    ) || {};

    return (

        <Card>

            <CardContent>

                <Stack
                    spacing={2}
                    alignItems="center"
                >

                    <Avatar
                        sx={{
                            width: 90,
                            height: 90
                        }}
                    >
                        {user.name?.charAt(0)}
                    </Avatar>

                    <Typography variant="h5">

                        {user.name || "John Doe"}

                    </Typography>

                    <Typography color="text.secondary">

                        {user.email || "john@example.com"}

                    </Typography>

                    <Chip

                        label={
                            user.roles?.join(", ")
                            || "ROLE_USER"
                        }

                        color="primary"

                    />

                </Stack>

            </CardContent>

        </Card>

    );

}