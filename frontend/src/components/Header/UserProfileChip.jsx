import {

    Avatar,

    Chip

} from "@mui/material";

export default function UserProfileChip({

    name = "John Doe"

}) {

    return (

        <Chip

            avatar={<Avatar>{name[0]}</Avatar>}

            label={name}

            color="primary"

            variant="outlined"

        />

    );

}