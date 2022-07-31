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
    private static final String TABLE_NAME = "UserClass";
    private static final String ID_COLUMN = "id";
    private static final String FIRST_NAME_COLUMN = "firstname";
    private static final String SURNAME_COLUM = "surname";
    private static final String USERNAME_COLUM = "emailorusername";
    private static final String PASSWORD_COLUM = "password";
    private static final String PROFESSION_COLLUM = "profession";


    public static String addUser(UserClass user) throws ClassNotFoundException {
        Class.forName("com.mysql.jdbc.Driver");
        try {
            Connection connection = DriverManager.getConnection(URL, USER_NAME, PASSWORD);
/*            String db = "create database " + DATABASE_NAME;
            String dbUsage = "use " + DATABASE_NAME;
            String table = "create table user (id int NOT NULL AUTO_INCREMENT, firstname varchar(20), surname varchar(20), emailorusername varchar(20), password varchar(20), profession varchar(20), PRIMARY KEY (id))";
            */
            String statement = "insert into user (id, firstname, surname, emailorusername, password, profession) values (?, ?, ?, ?, ?, ?)";
/*            PreparedStatement preparedDatabase = connection.prepareStatement(db);
            PreparedStatement databaseUsage = connection.prepareStatement(dbUsage);
            PreparedStatement preparedStatement1 = connection.prepareStatement(table);*/
            PreparedStatement preparedStatement2 = connection.prepareStatement(statement);
            preparedStatement2.setInt(1, user.getId());
            preparedStatement2.setString(2, user.getName());
            preparedStatement2.setString(3, user.getSurname());
            preparedStatement2.setString(4, user.getUsername());
            preparedStatement2.setString(5, user.getPassword());
            preparedStatement2.setString(6, user.getProfession());

/*            preparedDatabase.executeUpdate();
            databaseUsage.executeUpdate();
            preparedStatement1.executeUpdate();*/
            preparedStatement2.executeUpdate();

        } catch (SQLException e) {
            System.out.print("Something went wrong, please try again");
        }
        return null;
    }


    public static UserClass checkUser(String emailorusername, String password) throws ClassNotFoundException {
        Class.forName("com.mysql.jdbc.Driver");
        UserClass user = null;
        try {
            Connection connection = DriverManager.getConnection(URL, USER_NAME, PASSWORD);
            /*String db = "create database " + DATABASE_NAME;
            String dbUsage = "use " + DATABASE_NAME;*/
            String statement = "Select * from user where (emailorusername, password) values (?, ?)";
            /*PreparedStatement preparedDatabase = connection.prepareStatement(db);
            PreparedStatement databaseUsage = connection.prepareStatement(dbUsage);*/
            PreparedStatement preparedStatement = connection.prepareStatement(statement);
            preparedStatement.setString(1, emailorusername);
            preparedStatement.setString(2, password);

            /*preparedDatabase.executeUpdate();
            databaseUsage.executeUpdate();*/
            ResultSet rs = preparedStatement.executeQuery();

            while(rs.next()){
                user = new UserClass();
                user.setId(rs.getInt("id"));
                user.setName(rs.getString("firstname"));
                user.setSurname(rs.getString("surname"));
                user.setUsername(rs.getString("emailorusername"));
                user.setPassword(rs.getString("password"));
                user.setProfession(rs.getString("profession"));
            }

        } catch (SQLException e) {
            System.out.print("Something went wrong, please try again");
        }
        return user;
    }

}
