package com.learningjava.records;

/**
 * Modern Java – Records (final since Java 16).
 * Compact canonical constructors and compact record patterns.
 */
public record RecordExample(String name, int score) {

    // Compact canonical constructor for validation
    public RecordExample {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("score must be 0–100");
        }
        name = name != null ? name.strip() : "";
    }

    public static void main(String[] args) {
        var r = new RecordExample("  Alice  ", 85);
        System.out.println(r);
        System.out.println("Name: " + r.name() + ", Score: " + r.score());
    }
}
