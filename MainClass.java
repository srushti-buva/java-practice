package com.jbk;
import java.util.*;

public class MainClass {
	public static void main(String[] args) {
		List<Integer>ll=new LinkedList<>();
		ll.add(10);
		ll.add(20);
		ll.add(30);
		ll.addLast(40);
		
		
		//1.Iterator
		Iterator<Integer>i=ll.iterator();
		System.out.println("Iterator");
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		
		
		//2.For -Each Loop
		for(Integer x:ll) {
			System.out.println(x);
		}
		
		
		//3.ListIterator
		System.out.println("ListIterator");
		ListIterator<Integer>li=ll.listIterator();
		while(li.hasNext()) {
			System.out.println(li.next());
		}
	}

}
