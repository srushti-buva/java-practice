package com.tka;

public class AllArraysTypes {
	public static void main(String[] args) {
		//1. Byte Array
		byte b [] = {10,20,30};
		System.out.println("Byte Array");
		for(byte x : b) {
			System.out.println(x);
		}
		
		
		//2.Short Array
		short s []= {100,200,300};
		System.out.println("Short Array");
		for(short x:s) {
			System.out.println(x);
		}
		
		//3.Int Array
		int a []= {10,20,30,40};
		System.out.println("Int Array");
		for(int x:s) {
			System.out.println(x);
		}
		
		
		//4.Long Array
		long l []= {1000L,2000L,3000L};
		System.out.println("Long Array");
		for(long x:l) {
			System.out.println(x);
		}
		
		// 5.Float Array
		float f[]= {10.5f,20.5f,30.5f};
		System.out.println("Float Array");
		for(float x:f) {
			System.out.println(x);
		}
		
		//6.Double Array
		double d []= {10.55,20.75,30.99};
		System.out.println("Double Array");
		for(double x :d) {
			System.out.println(x);
		}
		
		//7.Char Array
		char c []= {'A','B','C','D','E'};
		System.out.println("Char Array");
		for(char x:c) {
			System.out.println(x);
				
		}
		
		
		//8.Boolean Array
		boolean bool []= {true,false,true};
		System.out.println("Boolean Array");
		for(boolean x:bool) {
			System.out.println(x);
		}
		
		//9.String Array
		String name[]= {"Ram","Shyam","Srushti","Prashant"};
		System.out.println("String Arrays");
		for(String x:name) {
			System.out.println(x);
		}
		
		//10.Object Array(Class)
		Student [] students = new Student[3];
		students[0]=new Student(1,"Rahul");
		students[1]=new Student(2,"Srushti");
		students[2]=new Student(3,"Prashant");
		System.out.println("Object Array:");
		for(Student x:students) {
			x.display();
		}
		
		
		//11.Interface Array
		Animal [] animals=new Animal[2];
		animals[0]=new Dog();
		animals[1]=new Cat();
		System.out.println("Interface Array");
		for(Animal x:animals) {
			x.sound();
		}
		
		
		
		//12.2D Array
		int [][]matrix= {
				{10,20,30},
				{40,50,50},
				{60,70,80}
		};
		System.out.println("2D Array");
		for(int i =0;i<matrix.length;i++) {
			for(int j = 0;j<matrix[i].length;j++) {
				System.out.print(matrix[i][j]+"");
			}
			System.out.println();
			
		}
		
		
		//13.Object Class Array
		Object[]obj= {10,20.5,"Java",'A',true};
		System.out.println("Object Class Array");
		for(Object x:obj) {
			System.out.println(x);
			
		}
					
		
		
		
		
	}

}
