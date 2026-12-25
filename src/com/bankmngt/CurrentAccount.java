package com.bankmngt;

public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, String customerName, double balance, double overdraftLimit) {
        super(accountNumber, customerName, balance);
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= (balance + overdraftLimit)) {
            balance -= amount;
        } else {
            throw new IllegalArgumentException("Invalid withdraw amount.");
        }
    }

    @Override
    public String toString() {
        return "CurrentAccount [AccountNumber=" + getAccountNumber() + ", CustomerName=" + getCustomerName() + ", Balance=" + getBalance() + ", OverdraftLimit=" + overdraftLimit + "]";
    }
}