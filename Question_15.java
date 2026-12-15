package com.jbk;

public class Question_15 {
	public static void main(String[] args) {
		int a [][]= {{2,4},{6,8}};
		int sum = 0;
		for(int i = 0;i<2;i++) {
			for(int j = 0;j<2;j++) {
				sum+=a[i][j];
			}
		}
		System.out.println(sum);
	}

}
