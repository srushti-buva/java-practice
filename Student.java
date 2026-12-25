package com.jbk;

public class Student {
	private byte id;
	private String name;
	private float marks;
	private int age;
	
	public void set(byte id) {
		this.id=id;
		
	}
	public int getId() {
		return id;
	}
	public void set(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	public void set(float marks) {
		this.marks=marks;
	}
	public float getMarks() {
		return marks;
	}
	public void set(int age) {
		this.age=age;
	}

}
