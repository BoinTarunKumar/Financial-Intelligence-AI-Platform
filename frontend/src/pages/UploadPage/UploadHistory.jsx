import {
    Card,
    CardContent,
    Chip,
    Table,
    TableBody,
    TableCell,
    TableHead,
    TableRow,
    Typography
} from "@mui/material";

const uploads = [

    {
        name: "BalanceSheet.pdf",
        status: "COMPLETED"
    },

    {
        name: "AnnualReport.pdf",
        status: "PROCESSING"
    },

    {
        name: "Revenue.xlsx",
        status: "QUEUED"
    }

];

export default function UploadHistory() {

    return (

        <Card sx={{ mt: 3 }}>

            <CardContent>

                <Typography
                    variant="h6"
                    mb={2}
                >

                    Recent Uploads

                </Typography>

                <Table>

                    <TableHead>

                        <TableRow>

                            <TableCell>

                                File

                            </TableCell>

                            <TableCell>

                                Status

                            </TableCell>

                        </TableRow>

                    </TableHead>

                    <TableBody>

                        {

                            uploads.map(file => (

                                <TableRow key={file.name}>

                                    <TableCell>

                                        {file.name}

                                    </TableCell>

                                    <TableCell>

                                        <Chip

                                            label={file.status}

                                            color="primary"

                                        />

                                    </TableCell>

                                </TableRow>

                            ))

                        }

                    </TableBody>

                </Table>

            </CardContent>

        </Card>

    );

}