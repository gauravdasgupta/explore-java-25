package com.learningjava.virtualthreads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Modern Java – Virtual threads (JEP 444, final in Java 21).
 * Millions of lightweight threads; ideal for I/O-bound workloads.
 */
public class VirtualThreadsExample {

    public static void main(String[] args) throws InterruptedException {
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 5; i++) {
                final int id = i;
                executor.submit(() -> {
                    System.out.println("Virtual thread " + id + ": " + Thread.currentThread());
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    return null;
                });
            }
        }
        // ExecutorService.close() waits for tasks
        System.out.println("All virtual threads finished.");
    }
}
