package com.jbk;

public class Shortest_String {
	public static void main(String[] args) {
		String arr [] = {"Java","is","Programming","Language"};
		String shortest =arr[0];
		for(int i =1;i<arr.length;i++) {
			if(arr[i].length() < shortest.length()) {
				shortest = arr[i];
			}
			
		}
		System.out.println(shortest);
		
	}

}
