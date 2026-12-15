package com.tka;

public class Question_10 {
	public static void main(String[] args) {
		int a [][] = {{10,20},{30,40}};
		a[1][0]=a[0][0] + a[0][1];
		System.out.println(a[1][0]);
	}

}
