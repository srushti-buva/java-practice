package com.tka;

public class Check_Element {
	public static void main(String[] args) {
		int arr []= {10,30,50,60,70};
		int num = 90;
		int count = 0;
		for(int i = 0;i<arr.length;i++) {
			if(arr[i]==num) {
				count++;
			}
		}
		if(count > 0) {
			System.out.println("Present");
		}
		else {
			System.out.println("Not Present");
		}
	}

}
