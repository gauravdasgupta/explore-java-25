package com.learningjava.patterns;

/**
 * Java 25 – Primitive types in patterns (JEP 507, third preview).
 * Pattern matching for instanceof and switch now supports primitive types.
 */
public class PrimitiveTypesInPatterns {

    public static void testInstanceof(Object obj) {
        if (obj instanceof int i) {
            System.out.println("int: " + i);
        } else if (obj instanceof long l) {
            System.out.println("long: " + l);
        } else if (obj instanceof double d) {
            System.out.println("double: " + d);
        } else if (obj instanceof boolean b) {
            System.out.println("boolean: " + b);
        } else {
            System.out.println("other: " + obj);
        }
    }

    public static void testSwitch(Object obj) {
        String result = switch (obj) {
            case int i -> "int " + i;
            case long l -> "long " + l;
            case double d -> "double " + d;
            case boolean b -> "boolean " + b;
            case String s -> "String " + s;
            case null -> "null";
            default -> "other: " + obj;
        };
        System.out.println(result);
    }

    public static void main(String[] args) {
        System.out.println("=== Primitive types in patterns ===");
        testInstanceof(42);
        testInstanceof(42L);
        testInstanceof(3.14);
        testInstanceof(true);
        testInstanceof("hello");

        System.out.println("\n--- Switch with primitives ---");
        testSwitch(100);
        testSwitch(200L);
        testSwitch("world");
    }
}
