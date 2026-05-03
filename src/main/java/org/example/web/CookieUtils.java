package org.example.web;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

public final class CookieUtils {
    private CookieUtils() {
    }

    public static void addLastLoginCookie(HttpServletResponse response, String value) {
        Cookie cookie = new Cookie("lastLogin", value);
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge(7 * 24 * 60 * 60);
        response.addCookie(cookie);
    }

    public static void removeLastLoginCookie(HttpServletResponse response) {
        Cookie cookie = new Cookie("lastLogin", "");
        cookie.setHttpOnly(true);
        cookie.setPath("/");
        cookie.setMaxAge(0);
        response.addCookie(cookie);
    }
}
