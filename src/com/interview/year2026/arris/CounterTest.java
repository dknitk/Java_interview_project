package com.interview.year2026.arris;

import java.util.concurrent.atomic.AtomicInteger;

public class CounterTest {
    static AtomicInteger count = new AtomicInteger(0);

    public static void main(String[] args) throws InterruptedException {
        Thread[] threads = new Thread[100];
        for(int i = 0; i < 100; i++){
            threads[i] = new Thread(() -> {
                for(int j = 0; j<1000; j++)
                    count.incrementAndGet();
            });
            threads[i].start();
        }
        for(Thread t : threads){
            t.join();
        }
        System.out.println(count.get());
    }
}
