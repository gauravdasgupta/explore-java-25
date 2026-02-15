package com.learningjava.switchlang;

/**
 * Modern Java – Switch expressions and pattern matching (Java 21+).
 * Arrow syntax, exhaustive handling, and pattern matching in switch.
 */
public class SwitchExpressionsExample {

    static String dayType(String day) {
        return switch (day.toLowerCase()) {
            case "monday", "tuesday", "wednesday", "thursday", "friday" -> "weekday";
            case "saturday", "sunday" -> "weekend";
            default -> throw new IllegalArgumentException("Unknown day: " + day);
        };
    }

    static String describe(Object o) {
        return switch (o) {
            case String s when s.length() > 5 -> "Long string: " + s;
            case String s -> "Short string: " + s;
            case Integer i -> "Integer: " + i;
            case null -> "null";
            default -> "Other: " + o;
        };
    }

    public static void main(String[] args) {
        System.out.println(dayType("Friday"));
        System.out.println(dayType("Saturday"));
        System.out.println(describe("hello"));
        System.out.println(describe("hi"));
        System.out.println(describe(42));
    }
}
