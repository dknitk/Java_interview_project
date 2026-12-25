package com.interview.thread;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class MainDemo {
    /*static final Object lock1 = new Object();
    static final Object lock2 = new Object();
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
         synchronized (lock1){
             System.out.println("T1 got Lock1 and waiting for Lock2");
             sleep(100);
             synchronized (lock2){
                 System.out.println("T1 got Lock2");
             }
         }
        }
        );
        *//*Thread t2 = new Thread(() -> {
            synchronized (lock2){
                System.out.println("T2 got Lock2 and waiting for Lock1");
                sleep(100);
                synchronized (lock1){
                    System.out.println("T2 got Lock 1");
                }
            }
        });*//*
        Thread t3 = new Thread(() -> {
            synchronized (lock1){
                System.out.println("T2 got Lock1 and waiting for Lock2");
                sleep(100);
                synchronized (lock2){
                    System.out.println("T2 got Lock 2");
                }
            }
        });
        t1.start();
        // t2.start();
        t3.start();

    }
    public static void sleep(int time){
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }*/

    static ReentrantLock l1 = new ReentrantLock();
    static ReentrantLock l2 = new ReentrantLock();

    public static void main(String[] args) {
        Runnable task = () -> {
            try {
                if (l1.tryLock(1, TimeUnit.SECONDS)) {
                    try {
                        Thread.sleep(100);
                        if (l2.tryLock(1, TimeUnit.SECONDS)) {
                            try { System.out.println("Got both locks, working"); }
                            finally { l2.unlock(); }
                        } else {
                            System.out.println("Could not get l2, releasing l1 and retrying");
                        }
                    } finally { l1.unlock(); }
                }
            } catch (Exception e) {}
        };
        new Thread(task).start();
        new Thread(task).start();
    }
}

