package com.interview.year2026;

public class SynchronizedKey {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Synchromized Example");

        Counter counter = new Counter();

        Thread t1 = new Thread(() -> {
            for(int i=0; i<10000; i++){
                counter.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for(int i=0; i<10000; i++){
                counter.increment();
            }
        });
        t1.start();
        t2.start();

        t1.join();
        t2.join();


        System.out.println("Final count = "+counter.count);
    }
}

class Counter{
    int count = 0;

    public int increment(){
        synchronized (this){
            count = count + 1;
        }
        return count;
    }
}
