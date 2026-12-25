package com.jbk;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Demo1 {
	public static void main(String[] args) {
		
		Student s = new Student();
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch03","root","root");
			Statement st=con.createStatement();
			//st.execute("Create Database batch03");
			//System.out.println("Database is Created");
			//st.execute("Create table Student(id int,name varchar(20),marks float,age int)");
			//System.out.println("Table is created");
			//st.execute("Insert into Student values(1,'Ram',45.0,21),(2,'Srushti',50.0,22),(3,'Diya',67.0,22),(4,'Rani',80.0,22),(5,'Shubham',34.0,40)");
			//System.out.println("Inserted succesfully");
			//st.execute("Delete from student where id =1");
			//System.out.println("Deleted Succesfully");
			//st.execute("Update Student Set name='Sadhvi' where id = 3");
			//System.out.println("Update Successfully");
		} catch (Exception e) {
		
			e.printStackTrace();
		}
		
	}

}
