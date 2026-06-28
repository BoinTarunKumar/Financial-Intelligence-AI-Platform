import {

    Breadcrumbs as MuiBreadcrumbs,

    Link,

    Typography

} from "@mui/material";

import NavigateNextIcon from "@mui/icons-material/NavigateNext";

export default function Breadcrumbs({

    items = []

}) {

    return (

        <MuiBreadcrumbs

            separator={<NavigateNextIcon fontSize="small" />}

        >

            {

                items.map((item, index) => (

                    index === items.length - 1 ?

                        <Typography key={index}>

                            {item.label}

                        </Typography>

                        :

                        <Link

                            key={index}

                            underline="hover"

                            color="inherit"

                            href={item.path}

                        >

                            {item.label}

                        </Link>

                ))

            }

        </MuiBreadcrumbs>

    );

}