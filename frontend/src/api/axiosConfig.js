import axios from "axios";

const axiosInstance = axios.create({
    baseURL: import.meta.env.VITE_API_URL || "http://localhost:8080/api",
    timeout: 30000,
    headers: {
        "Content-Type": "application/json"
    }
});

// Request Interceptor
axiosInstance.interceptors.request.use(
    (config) => {

        const token = localStorage.getItem("accessToken");

        if (token) {
            config.headers.Authorization = `Bearer ${token}`;
        }

        return config;
    },
    (error) => Promise.reject(error)
);

// Response Interceptor
axiosInstance.interceptors.response.use(

    (response) => response,

    (error) => {

        if (error.response) {

            switch (error.response.status) {

                case 401:
                    console.error("Unauthorized");

                    localStorage.removeItem("accessToken");
                    window.location.href = "/login";
                    break;

                case 403:
                    console.error("Forbidden");
                    break;

                case 500:
                    console.error("Internal Server Error");
                    break;

                default:
                    console.error(error.response.data?.message);
            }

        }

        return Promise.reject(error);
    }
);

export default axiosInstance;