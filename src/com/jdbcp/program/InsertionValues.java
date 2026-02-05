package com.jdbcp.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


public class InsertionValues {

	public static void main(String[] args) {
 
		try (

			Connection dbConn  = DriverManager.getConnection("jdbc:mysql://localhost:3306/advancejava","root","Gayathri@16");
			Statement dbStmt = dbConn.createStatement()){
			String sqlQuery1 = "INSERT INTO employee VALUES (105,'Mohan','deep','2025-03-24')";
		    int noOfRowsAffected = dbStmt.executeUpdate(sqlQuery1);
		    if(noOfRowsAffected != 0)
		    {
		    	System.out.println("Record 1 successfully saved.");
		    }

			
		} catch(SQLException sqlEx)
		{
			sqlEx.printStackTrace();
		} 
		
	}

}
