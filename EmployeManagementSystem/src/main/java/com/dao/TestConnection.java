package com.dao;

import java.sql.Connection;
import java.sql.SQLException;

public class TestConnection {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Connection con=DBConnection.getconnection();
		if(con !=null) {
			System.out.println("connection test successful");
		}else{
			System.out.println("connection falied");
			
		}
	}

}
