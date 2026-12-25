package com.interview.year2026.oopsdesign.singleton;

public class CalculatorMain {

    public static void main(String[] args) {
        /*Calculator calculator = Calculator.getInstance();
        System.out.println("Calculator Class:"+calculator.toString());
        System.out.println("Sum of Two Number:"+calculator.sum(10,10));

        Calculator calculator1 = Calculator.getInstance();
        System.out.println("Calculator Class:"+calculator1.toString());
        System.out.println("Sum of Two Number:"+calculator.sum(20,10));
        if(calculator.equals(calculator1)){
            System.out.println("Same Object");
        }else{
            System.out.println("Not Same Object");
        }*/

        Thread t1 = new Thread(() ->{
            // Calculator.getInstance();
        System.out.println(Calculator.getInstance());
        });

        Thread t2 = new Thread(() ->{
            // Calculator.getInstance();
            System.out.println(Calculator.getInstance());
        });
        t1.start();
        t2.start();
    }
}
