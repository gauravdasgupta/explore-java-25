package com.learningjava.scopedvalues;

import java.lang.ScopedValue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Java 25 – Scoped Values (JEP 506, final).
 * Lightweight, immutable, thread-safe alternative to ThreadLocal; works well with virtual threads.
 */
public class ScopedValueExample {

    static final ScopedValue<String> USER = ScopedValue.newInstance();

    public static void main(String[] args) throws InterruptedException {
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            executor.submit(() ->
                ScopedValue.where(USER, "Alice").run(() -> {
                    System.out.println("Thread: " + Thread.currentThread().getName() + " → User: " + USER.get());
                })
            );
            executor.submit(() ->
                ScopedValue.where(USER, "Bob").run(() -> {
                    System.out.println("Thread: " + Thread.currentThread().getName() + " → User: " + USER.get());
                })
            );
            Thread.sleep(200);
        }
    }
}
