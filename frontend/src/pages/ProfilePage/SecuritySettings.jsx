import {
    Button,
    Card,
    CardContent,
    Stack,
    Typography
} from "@mui/material";

export default function SecuritySettings() {

    return (

        <Card>

            <CardContent>

                <Typography
                    variant="h6"
                    mb={2}
                >

                    Security

                </Typography>

                <Stack spacing={2}>

                    <Button
                        variant="outlined"
                    >

                        Change Password

                    </Button>

                    <Button
                        variant="outlined"
                    >

                        Logout From All Devices

                    </Button>

                    <Button
                        color="error"
                        variant="contained"
                    >

                        Delete Account

                    </Button>

                </Stack>

            </CardContent>

        </Card>

    );

}