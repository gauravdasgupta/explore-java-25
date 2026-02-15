package com.learningjava.sealed;

/**
 * Modern Java – Sealed classes (final since Java 17).
 * Exhaustive switch over sealed hierarchy.
 */
public class SealedExample {

    static String describe(Shape shape) {
        return switch (shape) {
            case Circle c -> "Circle(radius=" + c.radius() + ", area=" + c.area() + ")";
            case Rectangle r -> "Rectangle(" + r.width() + "x" + r.height() + ", area=" + r.area() + ")";
        };
    }

    public static void main(String[] args) {
        Shape circle = new Circle(3);
        Shape rect = new Rectangle(4, 5);
        System.out.println(describe(circle));
        System.out.println(describe(rect));
    }
}
