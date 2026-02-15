package com.learningjava.sealed;

/**
 * Sealed interface – permitted subtypes are Circle and Rectangle.
 */
public sealed interface Shape permits Circle, Rectangle {
    double area();
}
