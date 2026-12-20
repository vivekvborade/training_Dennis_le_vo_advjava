
//package com.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegistrationServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Read form data
        String name = request.getParameter("name");
        String email = request.getParameter("email");

        // Send response to browser
        response.setContentType("text/html");

        response.getWriter().println(
                "<h1>Registration Successful!</h1>"
        );

        response.getWriter().println(
                "<h3>Name: " + name + "</h3>"
        );

        response.getWriter().println(
                "<h3>Email: " + email + "</h3>"
        );
    }
}
 