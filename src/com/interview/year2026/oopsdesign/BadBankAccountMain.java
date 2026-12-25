package com.interview.year2026.oopsdesign;

public class BadBankAccountMain {

    static BadBankAccount badBankAccount = new BadBankAccount();
    public static void main(String[] args) {
        badBankAccount.balance = 1000;
        System.out.println("Balance: "+ badBankAccount.balance);

        // Encapsulated
        BankAccount bankAccount = new BankAccount(100);
        System.out.println("Total Balance: "+ bankAccount.getBalance());

        // Encapsulated
        bankAccount.deposit(200);
        System.out.println("Total Balance: "+ bankAccount.getBalance());

        bankAccount.withdraw(200);
        System.out.println("Total Balance: "+ bankAccount.getBalance());

    }
}
