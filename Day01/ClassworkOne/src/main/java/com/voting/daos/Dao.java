package com.voting.daos;

import java.sql.Connection;

import com.voting.util.DBMain;

public class Dao implements AutoCloseable{
	protected Connection con;
	
	public Dao() throws Exception {
		// Create new Connection 
		con = DBMain.getConnection();
	}
	
	@Override
	public void close() throws Exception {
		// Close the connection 
		if(con != null) {
			con.close();
		}
	}
}
