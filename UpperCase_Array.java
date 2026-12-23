package com.jbk;

public class UpperCase_Array {
	public static void main(String[] args) {
		String arr[] = {"Java","Python","Sql"};
		for(int i =0;i<arr.length;i++) {
			String result="";
		

	            for (int j = 0; j < arr[i].length(); j++) {

	                char ch = arr[i].charAt(j);

	                if (ch >= 'a' && ch <= 'z') {
	                    ch = (char) (ch - 32);
	                }

	                result = result + ch;
	            }

	            System.out.println(result);
	        }
	    }
	}