package com.jdbcp.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class RecordInsertionDynamically {

    static final String url = "jdbc:mysql://localhost:3306/advancejava";
    static final String username = "root";
    static final String password = "Gayathri@16";

    public static void main(String[] args) {

        try (
            Connection conn = DriverManager.getConnection(url, username, password);
            Statement stmt = conn.createStatement();
            Scanner sc = new Scanner(System.in);
        ) {

            System.out.println("Enter employee id:");
            int employeeId = sc.nextInt();

            System.out.println("Enter first name:");
            String firstName = sc.next();

            System.out.println("Enter last name:");
            String lastName = sc.next();

            System.out.println("Enter date of joining (yyyy-mm-dd):");
            String dateOfJoining = sc.next();   // MySQL DATE format

            System.out.println("Enter email address:");
            String email = sc.next();

            System.out.println("Enter login password:");
            String password = sc.next();

            String sqlQuery =
                "INSERT INTO employee_information " +
                "(employee_id, first_name, last_name, date_of_joining, email_address, login_password) " +
                "VALUES (" +
                employeeId + ", '" +
                firstName + "', '" +
                lastName + "', '" +
                dateOfJoining + "', '" +
                email + "', '" +
                password + "')";

            int rowsAffected = stmt.executeUpdate(sqlQuery);

            if (rowsAffected == 1) {
                System.out.println("Record inserted successfully");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
