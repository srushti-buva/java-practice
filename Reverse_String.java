package com.jbk;

public class Reverse_String {
	public static void main(String[] args) {
		String arr[] = {"Java","Python","SQL","C++"};
		for(int i =0;i<arr.length;i++) {
			String rev ="";
			for(int j =arr[i].length()-1;j>=0;j--) {
				rev = rev + arr[i].charAt(j);
			}
			System.out.println(rev);
		}
	}

}
