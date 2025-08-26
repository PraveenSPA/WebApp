package com.colorsession.servlet;



import java.io.IOException;
import java.io.PrintWriter;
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

        String color = request.getParameter("color");
        color = (color == null) ? "" : color.trim().toLowerCase();

        if ("red".equals(color) || "blue".equals(color)) {
            HttpSession session = request.getSession(true);
            session.setAttribute("color", color);

            response.sendRedirect(request.getContextPath() + "/home");
        } else {
            HttpSession existing = request.getSession(false);
            if (existing != null) existing.invalidate();

            response.setContentType("text/html;charset=UTF-8");
            PrintWriter out = response.getWriter();
            out.println("<h2>Session not created</h2>");
            out.println("<a href='" + request.getContextPath() + "/index.html'>Try again</a>");
        }
    }
}
