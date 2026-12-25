package com.interview.year2026;

public class SealedClass {
    // Payment can only be there 3 types - compiler enforces
    public sealed interface Payment permits UpiPayment, CardPayment, CashPayment{}
    public final record UpiPayment(String upiId, double amount) implements Payment{}
    public final record CardPayment(String cardNo, double amount) implements Payment{}
    public final record CashPayment(double amount) implements Payment{}

    // Non-sealed example: allow open extension for one branch
    public sealed class Employee permits FullTime, Contract{}
    public final class FullTime extends Employee {}
    public non-sealed class Contract extends Employee {}

    double calculateFee(Payment p) {
        switch (p) {
            case UpiPayment upi -> { return 0.0; }
            case CardPayment card when card.amount() > 10000 -> { return card.amount() * 0.02; }
            case CardPayment card -> { return card.amount() * 0.01; }
            case CashPayment cash -> { return 10.0; }
        }
    }

    public static void main(String[] args) {

        System.out.println("Payment: ");
    }


}
