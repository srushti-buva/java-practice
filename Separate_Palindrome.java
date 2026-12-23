package com.jbk;

public class Separate_Palindrome {
	public static void main(String[] args) {
		  String arr[] = {"madam", "hello", "level", "java"};

	        String palindrome[] = new String[arr.length];
	        String nonPalindrome[] = new String[arr.length];

	        int p = 0;
	        int n = 0;

	        for (int i = 0; i < arr.length; i++) {

	            boolean flag = true;

	            for (int j = 0; j < arr[i].length() / 2; j++) {

	                if (arr[i].charAt(j) != arr[i].charAt(arr[i].length() - 1 - j)) {
	                    flag = false;
	                    break;
	                }
	            }

	            if (flag) {
	                palindrome[p] = arr[i];
	                p++;
	            } else {
	                nonPalindrome[n] = arr[i];
	                n++;
	            }
	        }

	        System.out.print("Palindrome: ");

	        for (int i = 0; i < p; i++) {
	            System.out.print(palindrome[i] + " ");
	        }

	        System.out.print("\nNon-Palindrome: ");

	        for (int i = 0; i < n; i++) {
	            System.out.print(nonPalindrome[i] + " ");
	        }
	    }
	}