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
        UserClass user = new UserClass();
        user.setName(request.getParameter("name"));
        user.setSurname(request.getParameter("surname"));
        user.setUsername(request.getParameter("emailorusername"));
        user.setPassword(request.getParameter("password"));
        user.setProfession(request.getParameter("profession"));

        String password = request.getParameter("password");
        String repeatPassword = request.getParameter("repeatpassword");

        String i = null;
        try {
            i = SQLTable.addUser(user);
        } catch (ClassNotFoundException e) {
            System.out.print("Something went wrong, please try again");
        }

        if (i != null && !Objects.equals(password, repeatPassword)) {
            //User with this username/email already exists hyperlink-ით Open Log in Page
            RequestDispatcher rd = request.getRequestDispatcher("RegistrationError.jsp");
            rd.include(request, response);
        } else {
            RequestDispatcher rd = request.getRequestDispatcher("User.jsp");
            rd.forward(request, response);
        }


    }

    public void destroy() {
    }
}