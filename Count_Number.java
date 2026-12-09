package com.tka;

public class Count_Number {
	public static void main(String[] args) {
		int arr [] = {10,30,40,50,60,10,10,10};
		int num = 10;
		int count = 0;
		for(int i = 0;i<arr.length;i++) {
			if(arr[i]==num) {
				count++;
			}
		}
		System.out.println("Count Element of Occurance : "+count);
	}

}
