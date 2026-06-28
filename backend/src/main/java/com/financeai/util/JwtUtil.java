package com.financeai.util;

import jakarta.servlet.http.HttpServletRequest;

public final class JwtUtil {

    private JwtUtil() {
    }

    /**
     * Extract JWT token from Authorization header.
     */
    public static String extractToken(HttpServletRequest request) {

        String header =
                request.getHeader(Constants.AUTHORIZATION);

        if (header != null &&
                header.startsWith(Constants.TOKEN_PREFIX)) {

            return header.substring(7);

        }

        return null;

    }

}