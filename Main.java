package com.jvm;
import java.util.*;
public class Main {
	public static void main(String[] args) {
		Set<Integer>ts=new TreeSet<>();
		ts.add(10);
		ts.add(50);
		ts.add(40);
		ts.add(20);
		
		//1.Iterator
		Iterator<Integer>i=ts.iterator();
		System.out.println("Iterator:");
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		
		
		//2.For Each Loop
		System.out.println("For Each");{
			for(Integer x : ts) {
				System.out.println(x);
			}
		}
		
	}

}
