package com.jdbcp.program;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;


public class UpdateTableRecords {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Connection dbConn = null;
		Statement statement = null;
		ResultSet resultSet = null;
		try { 
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/advancejava","root","Gayathri@16");
		    statement = dbConn.createStatement();
		    
		    System.out.print("Enter Employee ID : ");
		    int employeeId = sc.nextInt();
		    System.out.print("Enter the date of joining : ");
		    String dateOfJoining = sc.next();

		    
		    String sqlQuery = "UPDATE employee_information SET date_of_joining = '"+ dateOfJoining +"' WHERE employee_id = "+ employeeId +"";
			int noOfRowsEffected = statement.executeUpdate(sqlQuery);
			if(noOfRowsEffected != 0)
			{
				System.out.println("Employee data successfully updated. ");
			}
			else {
				System.out.println("Employee data not updated. ");
			}
			System.out.println(sqlQuery);

			
		} catch(ClassNotFoundException cnfEx)
		{
			cnfEx.printStackTrace();
		} catch(SQLException sqlEx)
		{
			sqlEx.printStackTrace();
		} finally {
			try {
				if(statement != null)
				{
					statement.close();

				}
				if(dbConn != null)
				{
					dbConn.close();

				}
			} catch(SQLException sqlEx)
			{
				sqlEx.printStackTrace();
			}
		}
	}

}
