package com.tka;
import java.util.ArrayList;

public class ForEachLoop {
	public static void main(String[] args) {
		ArrayList <String> list = new ArrayList<>();
		list.add("Java");
		list.add("Python");
		list.add("C++");
		list.add("SQL");
		list.add("React");
		for(String s :list) {
			System.out.println(s);
		}
		
	}

}
