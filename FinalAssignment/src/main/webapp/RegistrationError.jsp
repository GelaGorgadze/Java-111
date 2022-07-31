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
    <form action="registrationerror-servlet">
        <input type="submit" value="Register">
        <a href =Login.jsp>go back</a>
    </form>
</html>