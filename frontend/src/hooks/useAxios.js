import { useMemo, useEffect } from "react";

import axios from "axios";

import {

    getToken,

    logout

} from "../utils/jwtUtils";

import {

    API_BASE_URL,

    REQUEST_TIMEOUT

} from "../constants/constants";

export default function useAxios() {

    const axiosInstance = useMemo(() => {

        return axios.create({

            baseURL: API_BASE_URL,

            timeout: REQUEST_TIMEOUT,

            headers: {

                "Content-Type": "application/json",

                Accept: "application/json"

            }

        });

    }, []);

    useEffect(() => {

        const requestInterceptor =

            axiosInstance.interceptors.request.use(

                (config) => {

                    const token = getToken();

                    if (token) {

                        config.headers.Authorization =

                            `Bearer ${token}`;

                    }

                    return config;

                },

                (error) => {

                    return Promise.reject(error);

                }

            );

        const responseInterceptor =

            axiosInstance.interceptors.response.use(

                (response) => response,

                (error) => {

                    if (error.response?.status === 401) {

                        logout();

                        window.location.href = "/";

                    }

                    return Promise.reject(error);

                }

            );

        return () => {

            axiosInstance.interceptors.request.eject(

                requestInterceptor

            );

            axiosInstance.interceptors.response.eject(

                responseInterceptor

            );

        };

    }, [axiosInstance]);

    return axiosInstance;

}