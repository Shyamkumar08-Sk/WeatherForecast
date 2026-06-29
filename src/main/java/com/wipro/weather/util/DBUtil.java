package com.wipro.weather.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
	
	static Connection con = null;
	public static Connection getDBConnection() {
		if(con == null) {
			try {
				Class.forName("oracle.jdbc.driver.OracleDriver");
				String url = "jdbc:oracle:thin:@localhost:1521:XE";
				String user = "shyama";
				String pass = "shyama";
				con = DriverManager.getConnection(url,user,pass);
				
			}catch(Exception e) {
				System.out.println(e);
			}
		}
		return con;
	}

}
