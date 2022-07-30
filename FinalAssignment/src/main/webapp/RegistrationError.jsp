<%--
  Created by IntelliJ IDEA.
  User: gel14
  Date: 7/31/2022
  Time: 02:32
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
    <head>
        <title>Registration Error</title>
    </head>
    <h1><%= "Passwords do not match, please try again" %></h1>
    <form action="registration-servlet">
        <label >Enter your username or email: </label>
        <input type="text" id="emailOrUsername" name="emailOrUsername" placeholder="Username/Email" required><br>
        <label >Enter your password: </label>
        <input type="password" id="password" placeholder="Password" required><br>
        <label >Please, confirm password: </label>
        <input type="password" id="repeatpassword" placeholder="Repeat Password" required><br>
        <label >Enter your name: </label>
        <input type="text" id="name" placeholder="Name" required><br>
        <label >Enter your surname: </label>
        <input type="text" id="surName" placeholder="Surname" required><br>
        <label >Enter Your Profession: </label>
        <input type="text" id="profession"  placeholder="Profession"><br>
        <input type="submit" value="Register">
        <a href =Login.jsp>go back</a>
    </form>
</html>