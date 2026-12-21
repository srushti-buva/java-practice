package com.jbk;
import java.util.LinkedList;

public class AddFirstLast {
	public static void main(String[] args) {
		LinkedList <Integer> list = new LinkedList <>();
		list.add(10);
		list.add(20);
		list.addFirst(100);
		list.addLast(200);
		System.out.println(list);
	}

}
