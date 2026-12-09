package com.tka;

public class Even_Odd {
	
	public static void main(String[] args) {
		
		int arr [] = {10,20,45,67,80,93};
		int even = 0;
		int odd = 0;
		
		for(int i = 0;i<arr.length;i++) {
			if(arr[i]% 2 ==0) {
				even++;
			}
			else {
				odd++;
			}
			
		}
		System.out.println("Even : "+even);
		System.out.println("Odd : "+odd);
		
		
	}

}
