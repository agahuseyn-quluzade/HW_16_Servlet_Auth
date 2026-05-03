package org.example.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.time.Instant;

public class LoginServlet extends HttpServlet {
    private static final String USERNAME = "admin";
    private static final String PASSWORD = "password";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (!USERNAME.equals(username) || !PASSWORD.equals(password)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("text/plain");
            response.getWriter().write("Invalid username or password");
            return;
        }

        HttpSession session = request.getSession(true);
        session.setAttribute("user", username);

        CookieUtils.addLastLoginCookie(response, Instant.now().toString());

        response.setContentType("text/plain");
        response.getWriter().write("Login successful");
    }
}
