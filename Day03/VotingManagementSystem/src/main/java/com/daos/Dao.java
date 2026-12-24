package com.daos;

import java.sql.Connection;

import com.util.DbUtil;

public class Dao implements AutoCloseable {
    protected Connection con;

    public Dao() throws Exception {
        // Create a new Connection
        con = DbUtil.getConnection();
    }

    @Override
    public void close() throws Exception {
        // Close the connection
        if (con != null) {
            con.close();
        }
    }
}
