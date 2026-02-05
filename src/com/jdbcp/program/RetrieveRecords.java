package com.jdbcp.program;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class RetrieveRecords {

	public static void main(String[] args) {
		
		Connection dbConn = null;
		Statement statement = null;
		ResultSet resultSet = null;
		try { 
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/advancejava","root","Gayathri@16");
		    statement = dbConn.createStatement();
			String sqlQuery = "SELECT * FROM products";
			resultSet = statement.executeQuery(sqlQuery);
			while(resultSet.next())
			{
				int productId = resultSet.getInt("productId");
				String productName = resultSet.getString("name");
				String productType = resultSet.getString("type");
				int price = resultSet.getInt("price");
				
				System.out.println("Product ID :" + productId);
				System.out.println("Product Name :" + productName);
				System.out.println("Product Type :" + productType);
				System.out.println("Price :" + price);
				System.out.println();
			}


			
		} catch(ClassNotFoundException cnfEx)
		{
			cnfEx.printStackTrace();
		} catch(SQLException sqlEx)
		{
			sqlEx.printStackTrace();
		} finally {
			try {
				if(resultSet != null)
				{
				    resultSet.close();

				}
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
