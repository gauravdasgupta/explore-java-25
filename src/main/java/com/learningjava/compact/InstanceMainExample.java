package com.learningjava.compact;

/**
 * Java 25 – Instance main methods (JEP 512).
 * You can use an instance main (no static) for entry point.
 * Also: compact source files allow top-level void main() in a single file.
 */
public class InstanceMainExample {

    // Instance main – when this class is run as main class, JVM can invoke this if no static main(String[]) exists
    void main() {
        System.out.println("Hello from Java 25 instance main!");
    }

    // Static main so Maven exec plugin can run this class; delegates to instance main
    public static void main(String[] args) {
        new InstanceMainExample().main();
    }
}
