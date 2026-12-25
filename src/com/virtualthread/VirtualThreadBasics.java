package com.virtualthread;

public class VirtualThreadBasics {

    public static void main(String[] args) throws InterruptedException {

        // Method 1: Thread.ofVirtual() - the new API
        /*Thread virtualThread = null;//Thread.ofVirtual().name("My Virtual Thread").start(
                () -> {
                    System.out.println("Running in: " + Thread.currentThread());
                    System.out.println("Is Virtual: " + Thread.currentThread().isVirtual());
                }
        );
        virtualThread.join();*/

        // Method 2:
    }
}
