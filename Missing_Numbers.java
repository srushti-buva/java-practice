package com.tka;

public class Missing_Numbers {
	public static void main(String[] args) {
		int arr [] = { 1,2,4,5};
		int num = 5;
		int total = num * (num + 1)/2;
		int sum = 0;
		for(int i = 0;i< arr.length;i++) {
			sum = sum + arr[i];
			
		}
		System.out.println("Missing Number : "+ (total -sum ));
	}

}
