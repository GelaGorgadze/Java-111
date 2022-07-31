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

        /*String amogebuliEmail = request.getParameter("email"); //requests moyveba parametrad (field id);
        amogebuliEmail += "Welcome";
        request.setAttribute("chemiEmail", amogebuliEmail);*/

        String userName = request.getParameter("emailorusername");
        String password = request.getParameter("password");

        if (userName.equals("admin") && password.equals("admin")) {
            RequestDispatcher dispatcher = request.getRequestDispatcher("User.jsp");
            dispatcher.forward(request, response);
        } else {
            RequestDispatcher dispatcher = request.getRequestDispatcher("LoginError.jsp");
            dispatcher.forward(request, response);
        }

    }

    public void destroy() {
    }
}