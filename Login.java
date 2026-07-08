package com.kce.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/Login")
public class Login extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        String email = request.getParameter("email");
        String pass = request.getParameter("password");
        if ("administrator@kce.ac.in".equalsIgnoreCase(email)) {
            response.sendRedirect("Admin.jsp");
        } else {
            String username = email.split("@")[0];
            Cookie c = new Cookie("username", username);
            response.addCookie(c);
            HttpSession session = request.getSession();
            session.setAttribute("email", username);
            response.sendRedirect("User.jsp");  
        }
    }
}
