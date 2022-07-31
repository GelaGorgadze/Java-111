package com.example.finalassignment;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Objects;

@WebServlet(name = "userServlet", value = "/user-servlet")
public class UserServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String firstname = request.getParameter("firstname");
        String surname = request.getParameter("surname");
        String emailOrUsername = request.getParameter("emailorusername");
        String profession = request.getParameter("profession");
        String password = request.getParameter("password");
        String repeatPassword = request.getParameter("repeatpassword");

        request.setAttribute("firstname", firstname);
        surname+= "! your information has been updated!";
        request.setAttribute("surname", surname);

        RequestDispatcher dispatcher = request.getRequestDispatcher("User.jsp");
        dispatcher.forward(request, response);

        if (!Objects.equals(password, repeatPassword)) {
            //User with this username/email already exists hyperlink-ით Open Log in Page
            RequestDispatcher rd = request.getRequestDispatcher("RegistrationError.jsp");
            rd.include(request, response);
        } else {
            RequestDispatcher rd = request.getRequestDispatcher("User.jsp");
            rd.forward(request, response);
        }

    }

}
