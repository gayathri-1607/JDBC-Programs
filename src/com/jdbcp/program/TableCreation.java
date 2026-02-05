package com.jdbcp.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TableCreation {

    static final String url = "jdbc:mysql://localhost:3306/advancejava";
    static final String username = "root";
    static final String password = "Gayathri@16";

    public static void main(String[] args) {

        try (
            Connection conn = DriverManager.getConnection(url, username, password);
            Statement stmt = conn.createStatement();
        ) {

            String sqlQuery =
                "CREATE TABLE employee_information (" +
                "employee_id INT, " +
                "first_name VARCHAR(50), " +
                "last_name VARCHAR(50), " +
                "date_of_joining DATE, " +
                "email_address VARCHAR(50), " +
                "login_password VARCHAR(50)" +
                ")";

            stmt.executeUpdate(sqlQuery);
            System.out.println("Employee table created successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
