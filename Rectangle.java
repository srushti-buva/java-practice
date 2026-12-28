package com.jea;

public class Rectangle {
	int length;
	int width;
	
	Rectangle(int length,int width){
		this.length=length;
		this.width=width;
	}
	void calculateArea() {
		System.out.println("Area: "+(length * width));
	}
	

}
