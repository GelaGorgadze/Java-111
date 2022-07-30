<%--
  Created by IntelliJ IDEA.
  User: gel14
  Date: 7/31/2022
  Time: 02:25
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
    <form action="login-servlet">
        <label >Enter your username or email: </label>
        <input type="text" name="emailOrUsername" required><br>
        <label for="password">Enter your password: </label>
        <input type="password" id="password" name="password" required><br>
        <input type="submit" value="Login">
        <a href="Registration.jsp">Register </a>
    </form>
</html>
