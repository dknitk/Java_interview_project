package com.bankmngt;

public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountNumber, String customerName, double balance, double interestRate) {
        super(accountNumber, customerName, balance);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public void addInterest() {
        balance += balance * (interestRate / 100);
    }

    @Override
    public String toString() {
        return "SavingsAccount [AccountNumber=" + getAccountNumber() + ", CustomerName=" + getCustomerName() + ", Balance=" + getBalance() + ", InterestRate=" + interestRate + "]";
    }
}

