import {

    Card,

    CardContent,

    CircularProgress,

    Typography

} from "@mui/material";

export default function SearchResults({

    results,

    loading

}) {

    if (loading) {

        return <CircularProgress />;

    }

    if (!results.length) {

        return (

            <Typography>

                No search results found.

            </Typography>

        );

    }

    return (

        <>

            {

                results.map((item, index) => (

                    <Card

                        key={index}

                        sx={{ mb: 2 }}

                    >

                        <CardContent>

                            <Typography
                                variant="h6"
                            >

                                {item.documentName}

                            </Typography>

                            <Typography>

                                {item.content}

                            </Typography>

                            <Typography
                                color="primary"
                            >

                                Similarity Score :
                                {" "}
                                {item.score}

                            </Typography>

                        </CardContent>

                    </Card>

                ))

            }

        </>

    );

}