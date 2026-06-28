import {
    Button,
    Card,
    CardContent,
    Stack,
    TextField,
    Typography
} from "@mui/material";

export default function AccountSettings() {

    return (

        <Card>

            <CardContent>

                <Typography
                    variant="h6"
                    mb={2}
                >

                    Account Settings

                </Typography>

                <Stack spacing={2}>

                    <TextField
                        label="Full Name"
                        defaultValue="John Doe"
                    />

                    <TextField
                        label="Email"
                        defaultValue="john@example.com"
                    />

                    <Button
                        variant="contained"
                    >

                        Save Changes

                    </Button>

                </Stack>

            </CardContent>

        </Card>

    );

}