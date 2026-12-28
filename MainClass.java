package com.jbk;

public class MainClass {
	public static void main(String[] args) {
		BankAccount b = new BankAccount();
		System.out.println("Initial Balance: "+b.getBalance());
		b.deposit(500);
		b.withdraw(200);
		System.out.println("Final Balance: "+b.getBalance());
	}

}
