package com.example.finalassignment;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "loginServlet", value = "/login-servlet")
public class LoginServlet extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String userName = request.getParameter("emailOrUsername");
        String password = request.getParameter("password");

        if (userName.equals("admin") && password.equals("admin")) {
            response.sendRedirect("User.jsp");
        } else {
            response.sendRedirect("LoginError.jsp");
        }

    }

    public void destroy() {
    }
}