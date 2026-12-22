package com.tka;
import java.util.ArrayList;

public class AddElement {
	public static void main(String[] args) {
		ArrayList <Integer> list = new ArrayList<>();
		list.add(10);
		list.add(10);
		list.add(20);
		list.add(1, 50);
		System.out.println(list);
		
		
	}

}
