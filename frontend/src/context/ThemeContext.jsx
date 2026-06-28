import {

    createContext,

    useContext,

    useEffect,

    useMemo,

    useState

} from "react";

import {

    ThemeProvider,

    CssBaseline,

    createTheme

} from "@mui/material";

const ThemeContext = createContext(null);

const STORAGE_KEY = "app-theme";

export function CustomThemeProvider({ children }) {

    const [mode, setMode] = useState("light");

    useEffect(() => {

        const savedTheme = localStorage.getItem(STORAGE_KEY);

        if (

            savedTheme === "light" ||

            savedTheme === "dark"

        ) {

            setMode(savedTheme);

        }

    }, []);

    const toggleTheme = () => {

        setMode((previousMode) =>

            previousMode === "light"

                ? "dark"

                : "light"

        );

    };

    useEffect(() => {

        localStorage.setItem(

            STORAGE_KEY,

            mode

        );

    }, [mode]);

    const theme = useMemo(() =>

        createTheme({

            palette: {

                mode,

                primary: {

                    main: "#1976d2"

                },

                secondary: {

                    main: "#9c27b0"

                },

                success: {

                    main: "#2e7d32"

                },

                warning: {

                    main: "#ed6c02"

                },

                error: {

                    main: "#d32f2f"

                },

                background: {

                    default:

                        mode === "light"

                            ? "#f5f7fb"

                            : "#121212",

                    paper:

                        mode === "light"

                            ? "#ffffff"

                            : "#1e1e1e"

                }

            },

            shape: {

                borderRadius: 10

            },

            typography: {

                fontFamily: [

                    "Inter",

                    "Roboto",

                    "Arial",

                    "sans-serif"

                ].join(","),

                h4: {

                    fontWeight: 700

                },

                h5: {

                    fontWeight: 600

                },

                h6: {

                    fontWeight: 600

                },

                button: {

                    textTransform: "none",

                    fontWeight: 600

                }

            },

            components: {

                MuiButton: {

                    styleOverrides: {

                        root: {

                            borderRadius: 8

                        }

                    }

                },

                MuiCard: {

                    styleOverrides: {

                        root: {

                            borderRadius: 12

                        }

                    }

                },

                MuiPaper: {

                    styleOverrides: {

                        root: {

                            borderRadius: 12

                        }

                    }

                }

            }

        }),

    [mode]);

    const value = useMemo(() => ({

        mode,

        isDarkMode: mode === "dark",

        toggleTheme,

        setThemeMode: setMode

    }), [mode]);

    return (

        <ThemeContext.Provider value={value}>

            <ThemeProvider theme={theme}>

                <CssBaseline />

                {children}

            </ThemeProvider>

        </ThemeContext.Provider>

    );

}

export function useThemeContext() {

    const context = useContext(ThemeContext);

    if (!context) {

        throw new Error(

            "useThemeContext must be used inside CustomThemeProvider."

        );

    }

    return context;

}

export default ThemeContext;