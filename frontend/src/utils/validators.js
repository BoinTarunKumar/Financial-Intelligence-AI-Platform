/*
==========================================
Regular Expressions
==========================================
*/

const EMAIL_REGEX =
    /^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}$/;

const PASSWORD_REGEX =
    /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d).{8,}$/;

const USERNAME_REGEX =
    /^[A-Za-z0-9_.]{4,30}$/;

/*
==========================================
Generic Validation
==========================================
*/

export const isEmpty = (value) => {

    return (
        value === undefined ||
        value === null ||
        String(value).trim() === ""
    );

};

export const isNotEmpty = (value) => {

    return !isEmpty(value);

};

/*
==========================================
Email Validation
==========================================
*/

export const isValidEmail = (email) => {

    if (isEmpty(email)) {

        return false;

    }

    return EMAIL_REGEX.test(email);

};

/*
==========================================
Password Validation
==========================================
*/

export const isValidPassword = (password) => {

    if (isEmpty(password)) {

        return false;

    }

    return PASSWORD_REGEX.test(password);

};

export const getPasswordValidationMessage = () => {

    return (
        "Password must contain at least 8 characters, " +
        "one uppercase letter, one lowercase letter and one number."
    );

};

/*
==========================================
Username Validation
==========================================
*/

export const isValidUsername = (username) => {

    if (isEmpty(username)) {

        return false;

    }

    return USERNAME_REGEX.test(username);

};

/*
==========================================
File Validation
==========================================
*/

const SUPPORTED_EXTENSIONS = [

    "pdf",

    "doc",

    "docx",

    "txt",

    "csv",

    "xls",

    "xlsx"

];

const MAX_FILE_SIZE = 20 * 1024 * 1024;

export const validateFile = (file) => {

    if (!file) {

        return {

            valid: false,

            message: "Please select a file."

        };

    }

    const extension = file.name
        .split(".")
        .pop()
        .toLowerCase();

    if (!SUPPORTED_EXTENSIONS.includes(extension)) {

        return {

            valid: false,

            message:
                "Supported file types: PDF, DOC, DOCX, TXT, CSV, XLS, XLSX."

        };

    }

    if (file.size > MAX_FILE_SIZE) {

        return {

            valid: false,

            message:
                "Maximum file size allowed is 20 MB."

        };

    }

    return {

        valid: true,

        message: ""

    };

};

/*
==========================================
Semantic Search Validation
==========================================
*/

export const validateSearchQuery = (query) => {

    if (isEmpty(query)) {

        return {

            valid: false,

            message:
                "Please enter a search query."

        };

    }

    if (query.trim().length < 3) {

        return {

            valid: false,

            message:
                "Search query must contain at least 3 characters."

        };

    }

    return {

        valid: true,

        message: ""

    };

};

export const validateTopK = (value) => {

    return value >= 1 && value <= 20;

};

export const validateSimilarityThreshold = (value) => {

    return value >= 0.1 && value <= 1.0;

};

/*
==========================================
Chat Validation
==========================================
*/

export const validateChatMessage = (message) => {

    if (isEmpty(message)) {

        return {

            valid: false,

            message:
                "Please enter a message."

        };

    }

    if (message.length > 4000) {

        return {

            valid: false,

            message:
                "Maximum message length is 4000 characters."

        };

    }

    return {

        valid: true,

        message: ""

    };

};

/*
==========================================
Authentication Validation
==========================================
*/

export const validateLogin = ({
    username,
    password
}) => {

    if (isEmpty(username)) {

        return {

            valid: false,

            message:
                "Username is required."

        };

    }

    if (isEmpty(password)) {

        return {

            valid: false,

            message:
                "Password is required."

        };

    }

    return {

        valid: true,

        message: ""

    };

};

/*
==========================================
Registration Validation
==========================================
*/

export const validateRegistration = ({
    firstName,
    lastName,
    email,
    username,
    password
}) => {

    if (isEmpty(firstName)) {

        return {

            valid: false,

            message:
                "First name is required."

        };

    }

    if (isEmpty(lastName)) {

        return {

            valid: false,

            message:
                "Last name is required."

        };

    }

    if (!isValidEmail(email)) {

        return {

            valid: false,

            message:
                "Please enter a valid email."

        };

    }

    if (!isValidUsername(username)) {

        return {

            valid: false,

            message:
                "Invalid username."

        };

    }

    if (!isValidPassword(password)) {

        return {

            valid: false,

            message:
                getPasswordValidationMessage()

        };

    }

    return {

        valid: true,

        message: ""

    };

};

/*
==========================================
Export Default
==========================================
*/

const Validators = {

    isEmpty,

    isNotEmpty,

    isValidEmail,

    isValidPassword,

    getPasswordValidationMessage,

    isValidUsername,

    validateFile,

    validateSearchQuery,

    validateTopK,

    validateSimilarityThreshold,

    validateChatMessage,

    validateLogin,

    validateRegistration

};

export default Validators;