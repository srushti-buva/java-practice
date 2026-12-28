package com.jbk;

public class BankAccount {
	private int balance= 1000;
    public void deposit(int amount) {
	        balance = balance + amount;
	        System.out.println("Deposit: " + amount);
	}

	public void withdraw(int amount) {
	        balance = balance - amount;
	        System.out.println("Withdraw: " + amount);
	}

	public int getBalance() {
	        return balance;
	    }
	}