package com.interview.year2026.oopsdesign;

public class BankAccount {

    private double balance;
    public BankAccount(double  amount){
        deposit(amount);
    }

    public void deposit(double amount){

        if(amount <= 0){
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
    }

    public void withdraw(double amount){

        if(amount <= 0){
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        double balance = getBalance();
        if(amount > balance){
            throw new UnsupportedOperationException("Withdraw amount is greater than total Balance...");
        }
        balance -= amount;
    }
    public double getBalance(){
        return balance;
    }
}
