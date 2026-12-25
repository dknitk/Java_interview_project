package com.interview.year2026.arris;

public class OddEvenUsingThread {

    int n = 1;
    final int MAX = 10;
    final Object lock = new Object();

    void printOdd() throws InterruptedException {
        synchronized (lock){
            while(n <= MAX){
                if(n % 2 == 1){
                    System.out.println(Thread.currentThread().getName() + " : " + n++);
                    lock.notify();
                }else{
                    lock.wait();
                }
            }
        }
    }
    void printEven() throws InterruptedException {
        synchronized (lock){
            while(n <= MAX){
                if(n%2 == 0){
                    System.out.println(Thread.currentThread().getName() + " : "+n++);
                    lock.notify();
                }else{
                    lock.wait();
                }
            }
        }
    }

    public static void main(String[] args) {
        OddEvenUsingThread oddEvenUsingThread = new OddEvenUsingThread();

        new Thread(() -> {
            try{
                oddEvenUsingThread.printOdd();
            }catch (InterruptedException e){

            }
        }, "ODD").start();

        new Thread(() -> {
            try {
                oddEvenUsingThread.printEven();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "Even").start();
    }
}
