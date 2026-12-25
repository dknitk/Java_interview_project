package com.interview.year2026;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReentrantRWLockDemo {
    private final ReadWriteLock rw = new ReentrantReadWriteLock();
    private String data = "v1";

    String read(){
        rw.readLock().lock();
        try{
            return data;
        }finally {
            rw.readLock().unlock();
        }
    }
    void write(String v){
        rw.writeLock().lock();
        try{
            data = v;
        }finally {
            rw.writeLock().unlock();
        }
    }
    public static void main(String[] args) {
        System.out.println("Reentrant Read Write Lock Example");



    }
}
