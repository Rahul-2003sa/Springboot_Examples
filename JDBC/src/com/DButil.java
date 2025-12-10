package com;

import java.sql.*;

public class DButil {
	private static final String URL="jdbc:mysql://localhost:3306/collegedb";
	private static final String username="root";
	private static final String password="root";
	
	public static Connection getConnection() {
		Connection conn = null;
		try {
            Class.forName("com.mysql.cj.jdbc.Driver");
			conn=DriverManager.getConnection(URL, username, password);
		}catch(Exception e) {
			System.out.println(e);
		}
		return conn;
	}
	public static void close(Connection conn) {
		try {
			if(conn!=null) {
				conn.close();
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
	}

}
