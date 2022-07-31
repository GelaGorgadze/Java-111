package com.example.finalassignment;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Objects;

@WebServlet(name = "registrationerrorServlet", value = "/registrationerror-servlet")
public class RegistrationErrorServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        String name = request.getParameter("name");
        String lastName = request.getParameter("surname");
        String emailOrUsername = request.getParameter("emailOrUsername");
        String password = request.getParameter("password");
        String repeatPassword = request.getParameter("repeat password");


       RequestDispatcher rd = request.getRequestDispatcher("Registration.jsp");
            rd.include(request, response);
    }

    public void destroy() {
    }
}