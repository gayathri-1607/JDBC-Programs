package com.jdbcp.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;


public class ConnectionEstablishment {

	public static void main(String[] args) {
		
		Connection dbConn = null;
		Statement dbStmt = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver class found and loaded.");
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/advancejava","root","Gayathri@16");
			System.out.println("Connection established  with the database server.");
			dbStmt = dbConn.createStatement();
			System.out.println("Statement created on the database connection.");
			
		} catch(ClassNotFoundException cnfEx)
		{
			cnfEx.printStackTrace();
		} catch(SQLException sqlEx)
		{
			sqlEx.printStackTrace();
		} finally {
			try {
				if(dbStmt != null)
				{
					dbStmt.close();
					System.out.println("Statement closed. ");
				}
				if(dbConn != null)
				{
					dbConn.close();
					System.out.println("Connection closed. ");
				}
			} catch(SQLException sqlEx)
			{
				sqlEx.printStackTrace();
			}
		}
	}

}
