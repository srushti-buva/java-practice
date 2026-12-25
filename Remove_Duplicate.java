package com.tka;

public class Remove_Duplicate {
	public static void main(String[] args) {

        int arr[] = {10, 20, 30, 20, 40, 10};
        for(int i = 0;i<arr.length;i++) {
        	boolean duplicate = false;
        	for(int j = 0;j<i;j++) {
        		if(arr[i] == arr[j]) {
        			duplicate = true;
        			break;
        		}
        	}
        	if(duplicate == false) {
        		System.out.println(arr[i]);
        	}
        }
	}

}
