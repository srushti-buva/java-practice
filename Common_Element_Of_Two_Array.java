package com.tka;

public class Common_Element_Of_Two_Array {
	public static void main(String[] args) {
		int a []= {10,20,30,40,50,60,100,90};
		int b []= {10,20,30,6,7,8,9,10};
		for(int i = 0;i<a.length;i++) {
			for(int j = 0;j< b.length;j++) {
				if(a[i] == b[j] ){
					
					System.out.println(a[i]);	
					break;
				}
			}
			
		}
	
	}

}
