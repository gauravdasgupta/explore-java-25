package com.learningjava.constructors;

/**
 * Java 25 – Flexible constructor bodies (JEP 513, final).
 * You can now run statements before super() or this(), e.g. for validation.
 */
class Person {
    final int age;

    Person(int age) {
        this.age = age;
    }
}

class Employee extends Person {
    final String name;

    Employee(String name, int age) {
        // Validation before super() – previously had to be in a static helper
        if (age < 18 || age > 67) {
            throw new IllegalArgumentException("Age must be between 18 and 67");
        }
        super(age);
        this.name = name;
    }
}

public class FlexibleConstructorBodies {

    public static void main(String[] args) {
        var emp = new Employee("Alice", 35);
        System.out.println("Employee: " + emp.name + ", age: " + emp.age);

        try {
            new Employee("Bob", 16);
        } catch (IllegalArgumentException e) {
            System.out.println("Expected validation: " + e.getMessage());
        }
    }
}
