package com.tka;

public class Copy_Array1 {
	public static void main(String[] args) {
		int arr[]= {10,30,40,0,60};
		int copy[]=new int [arr.length];
		for(int i = 0;i<arr.length;i++) {
			copy[i]= arr[i];
		}
		for(int i = 0;i<copy.length;i++) {
			System.out.println(copy[i] + " ");
		}
	}

}
