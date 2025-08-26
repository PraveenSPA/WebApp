package com.colorsession.servlet;


import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/home")
public class Home extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("color") == null) {
            response.sendRedirect(request.getContextPath() + "/index.html");
            return;
        }

        String color = (String) session.getAttribute("color");

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<h2>Session existed: true</h2>");
        out.println("<p>Session ID: " + session.getId() + "</p>");
        out.println("<div style='width:200px;height:100px;background:" + color + ";'></div>");
        out.println("<br><a href='" + request.getContextPath() + "/logout'>Logout</a>");
    }
}
