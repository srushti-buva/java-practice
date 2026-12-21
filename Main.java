package com.jre;
import java.util.*;

public class Main {
	public static void main(String[] args) {
		Set<String>lhs=new LinkedHashSet<>();
		lhs.add("Java");
		lhs.add("Python");
		lhs.add("C");
		lhs.add("Java");
		
		
		//1.Iterator
		Iterator<String>i=lhs.iterator();
		System.out.println("Iterator:");
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		
		//2.For-Each Loop
		for(String s : lhs) {
			System.out.println(lhs);
		}
		
	
	    
	}

}
