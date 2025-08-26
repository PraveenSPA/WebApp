package com.webapp.servlets;


import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class Login extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String role = request.getParameter("role");

        // create session
        HttpSession session = request.getSession(true);
        session.setAttribute("username", username);
        session.setAttribute("role", role);

        // Redirect based on role
        switch (role) {
            case "manager":
                response.sendRedirect("manager.html");
                break;
            case "tl":
                response.sendRedirect("tl.html");
                break;
            case "trainee":
                response.sendRedirect("trainee.html");
                break;
            default:
                response.sendRedirect("index.html");
        }
    }
}

