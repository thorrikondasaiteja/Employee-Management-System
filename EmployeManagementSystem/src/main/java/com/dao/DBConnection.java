package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	
    private static String url = "jdbc:mysql://localhost:3306/employee_db";
    private static String password="root";
    private static String username="root";
    public static Connection getconnection() throws ClassNotFoundException, SQLException {
    	Connection con=null;
    	Class.forName("com.mysql.cj.jdbc.Driver");
    	con=DriverManager.getConnection(url,username,password);
    	System.out.println("database connected successfuly!");
    	
		return con;
    	
    	
    }
	
	

}
