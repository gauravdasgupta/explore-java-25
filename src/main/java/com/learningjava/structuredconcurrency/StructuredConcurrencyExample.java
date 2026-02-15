package com.learningjava.structuredconcurrency;

import java.util.concurrent.StructuredTaskScope;

/**
 * Java 25 – Structured Concurrency (JEP 505, fifth preview).
 * Run related tasks as a single unit; scope ensures they complete or are cancelled together.
 */
public class StructuredConcurrencyExample {

    static String fetchUser() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "Alice";
    }

    static String fetchOrder() {
        try {
            Thread.sleep(150);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "Order#42";
    }

    public static void main(String[] args) throws Exception {
        try (var scope = StructuredTaskScope.<String>open()) {
            var userTask = scope.fork(StructuredConcurrencyExample::fetchUser);
            var orderTask = scope.fork(StructuredConcurrencyExample::fetchOrder);

            scope.join();

            System.out.println(userTask.get() + " - " + orderTask.get());
        }
    }
}
