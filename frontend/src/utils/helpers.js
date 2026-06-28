/*
==========================================
Date & Time Helpers
==========================================
*/

export const formatDate = (date) => {

    if (!date) {

        return "-";

    }

    return new Date(date).toLocaleDateString("en-IN", {

        year: "numeric",

        month: "short",

        day: "numeric"

    });

};

export const formatDateTime = (date) => {

    if (!date) {

        return "-";

    }

    return new Date(date).toLocaleString("en-IN", {

        year: "numeric",

        month: "short",

        day: "numeric",

        hour: "2-digit",

        minute: "2-digit"

    });

};

export const timeAgo = (date) => {

    if (!date) {

        return "-";

    }

    const seconds = Math.floor(

        (Date.now() - new Date(date).getTime()) / 1000

    );

    const intervals = [

        { label: "year", value: 31536000 },

        { label: "month", value: 2592000 },

        { label: "day", value: 86400 },

        { label: "hour", value: 3600 },

        { label: "minute", value: 60 }

    ];

    for (const interval of intervals) {

        const count = Math.floor(seconds / interval.value);

        if (count >= 1) {

            return `${count} ${interval.label}${count > 1 ? "s" : ""} ago`;

        }

    }

    return "Just now";

};

/*
==========================================
File Helpers
==========================================
*/

export const formatFileSize = (bytes) => {

    if (!bytes || bytes === 0) {

        return "0 Bytes";

    }

    const units = [

        "Bytes",

        "KB",

        "MB",

        "GB",

        "TB"

    ];

    const index = Math.floor(

        Math.log(bytes) / Math.log(1024)

    );

    return `${(

        bytes /

        Math.pow(1024, index)

    ).toFixed(2)} ${units[index]}`;

};

export const getFileExtension = (fileName = "") => {

    return fileName

        .split(".")

        .pop()

        .toLowerCase();

};

export const getFileIconColor = (extension) => {

    switch (extension.toLowerCase()) {

        case "pdf":

            return "error";

        case "doc":

        case "docx":

            return "primary";

        case "xls":

        case "xlsx":

            return "success";

        case "csv":

            return "warning";

        case "txt":

            return "secondary";

        default:

            return "default";

    }

};

/*
==========================================
Search Helpers
==========================================
*/

export const truncateText = (

    text,

    maxLength = 200

) => {

    if (!text) {

        return "";

    }

    if (text.length <= maxLength) {

        return text;

    }

    return `${text.substring(0, maxLength)}...`;

};

export const highlightText = (

    text,

    keyword

) => {

    if (!text || !keyword) {

        return text;

    }

    const regex = new RegExp(

        `(${keyword})`,

        "gi"

    );

    return text.replace(

        regex,

        "<mark>$1</mark>"

    );

};

export const similarityPercentage = (score = 0) => {

    return `${(score * 100).toFixed(1)}%`;

};

export const similarityColor = (score = 0) => {

    if (score >= 0.90) {

        return "success";

    }

    if (score >= 0.75) {

        return "warning";

    }

    return "error";

};

/*
==========================================
Document Status Helpers
==========================================
*/

export const getStatusColor = (status) => {

    switch (status) {

        case "INDEXED":

            return "success";

        case "PROCESSING":

            return "warning";

        case "FAILED":

            return "error";

        case "UPLOADED":

            return "info";

        default:

            return "default";

    }

};

/*
==========================================
Chat Helpers
==========================================
*/

export const createChatTitle = (message) => {

    if (!message) {

        return "New Conversation";

    }

    return truncateText(message, 40);

};

export const copyToClipboard = async (text) => {

    try {

        await navigator.clipboard.writeText(text);

        return true;

    }

    catch (error) {

        console.error(error);

        return false;

    }

};

/*
==========================================
Array Helpers
==========================================
*/

export const sortByNewest = (items = []) => {

    return [...items].sort(

        (a, b) =>

            new Date(b.createdAt) -

            new Date(a.createdAt)

    );

};

export const groupBy = (

    array,

    key

) => {

    return array.reduce(

        (result, item) => {

            const group = item[key];

            result[group] = result[group] || [];

            result[group].push(item);

            return result;

        },

        {}

    );

};

/*
==========================================
Number Helpers
==========================================
*/

export const formatNumber = (number) => {

    return new Intl.NumberFormat(

        "en-IN"

    ).format(number);

};

export const formatPercentage = (value) => {

    return `${Number(value).toFixed(2)}%`;

};

/*
==========================================
Download Helper
==========================================
*/

export const downloadJson = (

    data,

    filename

) => {

    const blob = new Blob(

        [

            JSON.stringify(

                data,

                null,

                2

            )

        ],

        {

            type: "application/json"

        }

    );

    const url = window.URL.createObjectURL(blob);

    const link = document.createElement("a");

    link.href = url;

    link.download = filename;

    link.click();

    window.URL.revokeObjectURL(url);

};

/*
==========================================
Export Default
==========================================
*/

const Helpers = {

    formatDate,

    formatDateTime,

    timeAgo,

    formatFileSize,

    getFileExtension,

    getFileIconColor,

    truncateText,

    highlightText,

    similarityPercentage,

    similarityColor,

    getStatusColor,

    createChatTitle,

    copyToClipboard,

    sortByNewest,

    groupBy,

    formatNumber,

    formatPercentage,

    downloadJson

};

export default Helpers;