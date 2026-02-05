package com.jdbcp.program;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class DropTable {

	public static void main(String[] args) {

		try ( Connection

			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/advancejava","root","Gayathri@16");
		    Statement statement = dbConn.createStatement() ) {
			String sqlQuery = "	drop table products";
			statement.execute(sqlQuery);
			System.out.println("Table deleted succesfully");


			
		}  catch(SQLException sqlEx)
		{
			sqlEx.printStackTrace();
		} 
		
	}

}
