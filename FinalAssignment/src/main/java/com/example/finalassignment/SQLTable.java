package com.example.finalassignment;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import java.sql.*;

@WebServlet(name = "sqlTable", value = "/sql-table")
//@WebServlet("/UpdateJdbcQueryServlet")
public class SQLTable extends HttpServlet {

    




    private static final int PORT = 3306;
    private static final String DATABASE_NAME = "db";
    private static final String URL = "jdbc:mysql://localhost:" + PORT + "/" + DATABASE_NAME;
    private static final String USER_NAME = "root";
    private static final String PASSWORD = "Ge|son@2011";
    private static final String TABLE_NAME = "people";
    private static final String ID_COLUMN = "id";
    private static final String FIRST_NAME_COLUMN = "name";
    private static final String SURNAME_COLUM = "surname";
    private static final String USERNAME_COLUM = "emailOrUsername";
    private static final String PASSWORD_COLUM = "password";
    private static final String PROFESSION_COLLUM = "profession";




















    private static void selectExample() throws ClassNotFoundException {
        Class.forName("com.mysql.jdbc.Driver");

        try {
            //კლასის    ცვლადის   = მნიშვნელობა
            Connection connection = DriverManager.getConnection(URL, USER_NAME, PASSWORD);
            String statement = "select * from " + TABLE_NAME + " where FIRST_NAME_COLUMN != null";
            PreparedStatement preparedStatement = connection.prepareStatement(statement);
            //ტიპი  სახელი
            ResultSet rs = preparedStatement.executeQuery();
            while(rs.next()){
                System.out.println(rs.getInt(ID_COLUMN) + " " + rs.getString(FIRST_NAME_COLUMN) + " " + rs.getString(SURNAME_COLUM) + " " + rs.getString(USERNAME_COLUM) + " " + rs.getString(PROFESSION_COLLUM));
            }

        } catch (SQLException e) {
            System.out.print("Something went wrong, please try again");
        }
    }


    private static void insertExample() throws ClassNotFoundException {
        Class.forName("com.mysql.jdbc.Driver");

        try {
            Connection connection = DriverManager.getConnection(URL, USER_NAME, PASSWORD);
            String statement = "insert into people (id, firstName, surname, emailOrUsername, password, profession) values (?, ?, ?, ?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(statement);
            preparedStatement.setString(1, "Auto_increment");
            preparedStatement.setString(2, "firstName");
            preparedStatement.setString(3, "surname");
            preparedStatement.setString(4, "emailOrUsername");
            preparedStatement.setString(5, "password");
            preparedStatement.setString(6, "profession");



            //ტიპი  სახელი
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            System.out.print("Something went wrong, please try again");
        }
    }





}
