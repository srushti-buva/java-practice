package com.tka;

public class Average_Of_Array {
	
	public static void main(String[] args) {
		
		int arr [] = {10,20,30,40,50,60};
		
		int sum = 0;
		
		for(int i = 0;i<arr.length;i++) {
			sum +=arr[i];
		}
		double avg = sum/arr.length;
		System.out.println("Average : " + avg);
	}
	

}
