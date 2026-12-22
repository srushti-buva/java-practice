package com.tka;
import java.util.ArrayList;
import java.util.Arrays;

public class RemoveDuplicate {
	public static void main(String[] args) {
		ArrayList <Integer> result = new ArrayList<>(Arrays.asList(10,20,30,40,50,10,30,60,90,45));
		for(int i =0;i<result.size();i++) {
			if(!result.contains(result.get(i))) {
				result.add(result.get(i));
			}
		}
		System.out.println(result);
	}

}
