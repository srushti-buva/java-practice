package com.jbk;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Demo {
	public static void main(String[] args) {
		
		//Driver Class Load /Register
		//forName is a method of Class and it is static method called using className like Class.
		//Connection is an Interface
		//Connection is a return type of getConnection method
		//DriverManager is a class
		//getConnection is a method present in DriverManager Class
		//getConnection method is a static method which is called using className -DriverManager
		//createStatement is a method of Connection Interface
		//Statement is an Interface
		//createStatement method has return type is Statement
		//Statement has a method called excute()
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306", "root", "root");
			Statement st =con.createStatement();
			st.execute("Create database batch43");
			System.out.println("Database is created");
			
			
			
			
			System.out.println("Connection Succrssful...");
			System.out.println("Driver Class register successfully...");
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}

}
