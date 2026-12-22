package com.voting.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBMain {
	private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
	private static final String DB_URL = "jdbc:mysql://localhost:3306/classwork";
	private static final String DB_USER = "manager";
	private static final String DB_PASSWORD = "elitebook";
	
	static {
		try {
			// Load and register driver 
			Class.forName(DB_DRIVER);
		} catch (Exception e) {
			e.printStackTrace();
			System.exit(1);
		}
	}
	
	public static Connection getConnection() throws Exception{
		Connection con =  DriverManager.getConnection(DB_URL,DB_USER,DB_PASSWORD);
		return con;
	}
}
