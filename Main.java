package com.tka;
import java.util.*;

public class Main {
	public static void main(String[] args) {
		List<String>al=new ArrayList<>();
		al.add("Java");
		al.add("Python");
		al.add("C");
		al.add("SQL");
		
		
		//1.Iterator
		System.out.println("Iterator:");
		Iterator<String>i=al.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		
		
		//2.For-Each Loop
		System.out.println("For Each:");
		for(String s :al) {
			System.out.println(s);
		}
		
		
		//3.ListIterator
		System.out.println("ListIterator");
		ListIterator<String>li=al.listIterator();
		while(li.hasNext()) {
			System.out.println(li.next());
		}
		
		System.out.println("ListIterator Backword");
		while(li.hasPrevious()) {
			System.out.println(li.previous());
		}
		
	}

}
