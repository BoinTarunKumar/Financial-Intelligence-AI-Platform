import { useState, useEffect } from "react";

/**
 * Delays updating the returned value until
 * after the specified delay has elapsed.
 *
 * @param {*} value Value to debounce
 * @param {number} delay Delay in milliseconds
 * @returns {*} Debounced value
 */

export default function useDebounce(

    value,

    delay = 500

) {

    const [debouncedValue, setDebouncedValue] = useState(value);

    useEffect(() => {

        const timer = setTimeout(() => {

            setDebouncedValue(value);

        }, delay);

        return () => {

            clearTimeout(timer);

        };

    }, [value, delay]);

    return debouncedValue;

}