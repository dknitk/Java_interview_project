package com.interview.year2026.arris;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProducerConsumer {
    public static void main(String[] args) {
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);
        Thread producer = new Thread(() -> {
            for(int i = 1; i <=10; i++){
                try {
                    queue.put(i);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Produced:"+ i);
            }
        });

        Thread consumer = new Thread(() -> {
            for (int i = 1; i<=10; i++){
                try {
                    int val = queue.take();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Consumerd : "+i);
            }
        });

        producer.start();
        consumer.start();
    }
}
