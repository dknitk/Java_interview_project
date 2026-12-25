package com.interview.year2026;

import java.util.concurrent.*;

public class ExecutiveServiceDemo1 {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        Callable<Integer> task = () -> {
          int sum = 0;
          for(int i = 1; i <= 100; i++){
              sum += i;
          }
            return sum;
        };
        Future<Integer> future = pool.submit(task);
        System.out.println("Doining Another Task.....");
        System.out.println("Result = " + future.get());
        pool.shutdown();
    }
}
