package com.tka;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Student {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch1343","root","root");
		Statement s = c.createStatement();
		s.executeUpdate("update student set name = 'sadhvi' where std_id=102");
		//c.commit();
		System.out.println("Inserted .../");
		c.close();
		
				
		
	}
	
}
