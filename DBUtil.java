package com.wipro.weather.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
	public static Connection getDBConnection() {
		try {
			Class.forName("oracle.jdbc.OracleDriver");
			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "pradeep", "pradeep");
			return con;
		} catch (Exception e) {
			System.out.println(e);
			return null;
		}
	}
}
