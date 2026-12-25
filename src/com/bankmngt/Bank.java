package com.bankmngt;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private List<Account> accounts = new ArrayList<>();

    public void createSavingsAccount(String accountNumber, String customerName, double initialDeposit, double interestRate) {
        Account account = new SavingsAccount(accountNumber, customerName, initialDeposit, interestRate);
        accounts.add(account);
    }

    public void createCurrentAccount(String accountNumber, String customerName, double initialDeposit, double overdraftLimit) {
        Account account = new CurrentAccount(accountNumber, customerName, initialDeposit, overdraftLimit);
        accounts.add(account);
    }

    public Account findAccount(String accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    public List<Account> viewAccounts() {
        return new ArrayList<>(accounts);
    }
}
