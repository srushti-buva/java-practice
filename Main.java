package com.jae;
import java.util.*;

public class Main {
	public static void main(String[] args) {
		Vector<String>v=new Vector<>();
		v.add("Red");
		v.add("Blue");
		v.add("Green");
		
		
		//1.Iterator
		Iterator<String>i=v.iterator();
		System.out.println("Iterator");
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		
		
		//2.For Each
		System.out.println("For Each Loop");
		for(String s :v) {
			System.out.println(v);
		}
		
		
		//3.ListIterator
		ListIterator<String>li=v.listIterator();
		System.out.println("List Iterator");
		while(li.hasNext()) {
			System.out.println(li.next());
		}
		
		
		//4.Enumeration
		Enumeration<String>e=v.elements();
		System.out.println("Enumeration: ");
		while(e.hasMoreElements()) {
			System.out.println(e.nextElement());
		}
		
	}

}
