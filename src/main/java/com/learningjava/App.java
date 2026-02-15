package com.learningjava;

/**
 * Default entry point. Run individual examples with:
 * mvn exec:java -Dexec.mainClass="com.learningjava.patterns.PrimitiveTypesInPatterns"
 * (and similar for other classes below).
 */
public class App {

    public static void main(String[] args) {
        System.out.println("Java 25 Practice Playground");
        System.out.println("==========================\n");
        System.out.println("Run a specific example with:");
        System.out.println("  mvn exec:java -Dexec.mainClass=\"com.learningjava.<package>.<Class>\"\n");
        System.out.println("Examples:");
        System.out.println("  • com.learningjava.patterns.PrimitiveTypesInPatterns     (JEP 507 – primitive patterns)");
        System.out.println("  • com.learningjava.constructors.FlexibleConstructorBodies (JEP 513 – flexible constructors)");
        System.out.println("  • com.learningjava.scopedvalues.ScopedValueExample      (JEP 506 – ScopedValue)");
        System.out.println("  • com.learningjava.structuredconcurrency.StructuredConcurrencyExample");
        System.out.println("  • com.learningjava.crypto.KeyDerivationExample          (JEP 510 – KDF)");
        System.out.println("  • com.learningjava.records.RecordExample");
        System.out.println("  • com.learningjava.sealed.SealedExample");
        System.out.println("  • com.learningjava.virtualthreads.VirtualThreadsExample");
        System.out.println("  • com.learningjava.switchlang.SwitchExpressionsExample");
        System.out.println("  • com.learningjava.compact.InstanceMainExample");
    }
}
