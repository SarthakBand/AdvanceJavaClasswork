package com.fruitdbbasic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.DriverPropertyInfo;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;

@WebServlet("/fruitdb")
public class FruitDbBasicServlet extends HttpServlet{

	private Connection con;
	private PreparedStatement statement;
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
		String DB_URL = "jdbc:mysql://localhost:3306/test"; 
		String DB_USER = "KD1_Sarthak_98764";
		String DB_PASSWORD = "elitebook";
		
		try {
			// Load the Driver 
			Class.forName(DB_DRIVER);
			// Open the connection 
			con = DriverManager.getConnection(DB_URL,DB_USER,DB_PASSWORD);
		}catch (Exception e) {
			
		}
	}
}
