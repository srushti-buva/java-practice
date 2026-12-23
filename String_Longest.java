package com.jbk;

public class String_Longest {
	public static void main(String[] args) {
		String arr[]= {"Java","Python","Programming","Python"};
		String longest = arr[0];
		for(int i =1;i<arr.length;i++) {
			if(arr[i].length() > longest.length()) {
				longest = arr[i];
			}
		}
		System.out.println(longest);
	}

}
