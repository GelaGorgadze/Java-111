<%--
  Created by IntelliJ IDEA.
  User: gel14
  Date: 7/31/2022
  Time: 02:37
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
  <h1><%= "Either username or password was incorrect, please try again" %>
  </h1>
  <form action="login-servlet">
    <label >Email or username: </label>
    <input type="text" name="email or username" required><br>
    <label for="password">Password: </label>
    <input type="password" id="password" name="password" required><br>
    <input type="submit" value="Login">
    <a href="Registration.jsp">Register </a>
  </form>
</html>