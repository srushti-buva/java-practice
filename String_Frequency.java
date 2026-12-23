package com.jbk;

public class String_Frequency {
	public static void main(String[] args) {
		  String arr[] = {"Apple", "Mango", "Apple", "Banana", "Mango", "Apple"};

	        for (int i = 0; i < arr.length; i++) {

	            int count = 0;

	            for (int j = 0; j < arr.length; j++) {

	                if (arr[i].equals(arr[j])) {
	                    count++;
	                }
	            }

	            boolean repeated = false;

	            for (int k = 0; k < i; k++) {

	                if (arr[i].equals(arr[k])) {
	                    repeated = true;
	                    break;
	                }
	            }

	            if (!repeated) {
	                System.out.println(arr[i] + " = " + count);
	            }
	        }
	    }
	}