package com.example.finalassignment;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Objects;

@WebServlet(name = "registrationServlet", value = "/registration-servlet")
public class RegistrationServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String name = request.getParameter("name");
        String lastName = request.getParameter("surname");
        String emailOrUsername = request.getParameter("emailorusername");
        String password = request.getParameter("password");
        String repeatPassword = request.getParameter("repeatpassword");


        if (!Objects.equals(password, repeatPassword)) {
            //User with this username/email already exists hyperlink-ით Open Log in Page
            RequestDispatcher rd = request.getRequestDispatcher("RegistrationError.jsp");
            rd.include(request, response);
        } else {
            RequestDispatcher rd = request.getRequestDispatcher("User.jsp");
            rd.forward(request, response);
        }


        /*String amogebuliEmail = request.getParameter("email"); //requests moyveba parametrad (field id);
        amogebuliEmail += " Welcome to my stupid website";
        request.setAttribute("chemiEmail", amogebuliEmail);*/

    }

    public void destroy() {
    }
}