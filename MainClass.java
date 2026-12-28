package com.jdk;

public class MainClass {
	public static void main(String[] args) {
		Car c = new Car();
		
		//Setting values 
		c.setBrand("BMW");
		c.setPrice(500000);
		
		//Getting Values
		System.out.println("Car Brand is : "+c.getBrand());
		System.out.println("Car Price is : "+c.getPrice());
	}

}
