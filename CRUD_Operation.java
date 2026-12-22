package com.tka;
import java.util.*;
public class CRUD_Operation {
	public static void main(String[] args) {
		ArrayList <String> list=new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		//Create 
		list.add("String");
		list.add("Java");
		list.add("SQL");
		list.add("Python");
		System.out.println("After Adding: "+list);
		
		
		//Read
		System.out.println("\nReading Elements:");
		for(String s :list) {
			System.out.println(s);
		}
		
		
		//Update
		list.set(1, "JavaScript");
		System.out.println("\nAfter Updating: "+list);
		
		
		//Delete
		list.remove("SQL");
		System.out.println("\nAfter Deleting: "+list);
		sc.close();
	}

}
