<%--
  Created by IntelliJ IDEA.
  User: gel14
  Date: 7/31/2022
  Time: 02:29
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
    <head>
        <title>User Page</title>
    </head>
    <h1><%= "Welcome! " + request.getAttribute("firstname") + " " + request.getAttribute("surname") %></h1>
    <h1><%= " " %></h1>
    <form action="user-servlet">
        <label >Enter your username or email: </label>
        <input type="text" name="emailorusername" placeholder="Username/Email" required><br>
        <label >Enter your password: </label>
        <input type="password" name="password" placeholder="Password" required><br>
        <label >Please, confirm password: </label>
        <input type="password" name="repeatpassword" placeholder="Repeat Password" required><br>
        <label >Enter your name: </label>
        <input type="text" name="firstname" placeholder="Name" required><br>
        <label >Enter your surname: </label>
        <input type="text" name="surname" placeholder="Surname" required><br>
        <label >Enter Your Profession: </label>
        <input type="text" name="profession"  placeholder="Profession"><br>
        <input type="submit" value="Update">
        <a href =Login.jsp>Sign out</a>
    </form>
</html>