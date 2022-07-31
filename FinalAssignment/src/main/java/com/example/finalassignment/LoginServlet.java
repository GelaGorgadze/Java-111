package com.example.finalassignment;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "loginServlet", value = "/login-servlet")
public class LoginServlet extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        UserClass user = new UserClass();
        String userName = request.getParameter("emailorusername");
        String password = request.getParameter("password");

        try {
            user = SQLTable.checkUser(userName, password);
        } catch (ClassNotFoundException e) {
            System.out.print("Something went wrong, please try again");;
        }

        UserClass i = null;
        try {
            i = SQLTable.checkUser(request.getParameter("emailorusername"), request.getParameter("password"));
        } catch (ClassNotFoundException e) {
            System.out.print("Something went wrong, please try again");
        }

        RequestDispatcher dispatcher;
        if (i != null) {
            dispatcher = request.getRequestDispatcher("User.jsp");
        } else {
            dispatcher = request.getRequestDispatcher("LoginError.jsp");
        }
        dispatcher.forward(request, response);

    }

    public void destroy() {
    }
}