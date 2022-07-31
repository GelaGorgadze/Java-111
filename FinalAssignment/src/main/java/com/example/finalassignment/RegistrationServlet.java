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
        user.setName(request.getParameter("firstname"));
        user.setSurname(request.getParameter("surname"));
        user.setUsername(request.getParameter("emailorusername"));
        user.setPassword(request.getParameter("password"));
        user.setProfession(request.getParameter("profession"));

        String firstname = request.getParameter("firstname");
        String surname = request.getParameter("surname");
        String password = request.getParameter("password");
        String repeatPassword = request.getParameter("repeatpassword");

        request.setAttribute("firstname", firstname);
        request.setAttribute("surname", surname);

        /*String i = null;
        try {
            i = SQLTable.addUser(user);
        } catch (ClassNotFoundException e) {
            System.out.print("Something went wrong, please try again");
        }*/

        int i = 0;
        try {
            i = SQLTable.addUser(user);
        } catch (ClassNotFoundException e) {
            System.out.print("Something went wrong, please try again");
        }

        RequestDispatcher dispatcher;
        if (i > 0 && Objects.equals(password, repeatPassword)) {
            //User with this username/email already exists hyperlink-ით Open Log in Page
            dispatcher = request.getRequestDispatcher("User.jsp");
        } else {
            dispatcher = request.getRequestDispatcher("RegistrationError.jsp");
        }
        dispatcher.forward(request, response);


    }

    public void destroy() {
    }
}