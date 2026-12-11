/*
 * Widening Casting in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-widening-casting
 *
 * Run:  java basics/java-widening-casting/WideningCasting.java
 */
import java.util.ArrayList;
import java.util.List;

public class WideningCasting {

    static class Animal { void speak() { System.out.println("..."); } }
    static class Dog extends Animal { @Override void speak() { System.out.println("Woof!"); } }
    static class Cat extends Animal { @Override void speak() { System.out.println("Meow!"); } }

    static void printArea(double radius) {
        System.out.printf("area for radius %.1f = %.2f%n", radius, Math.PI * radius * radius);
    }

    static void show(long x)   { System.out.println("show(long): " + x); }
    static void show(double x) { System.out.println("show(double): " + x); }

    public static void main(String[] args) {
        section("Widening order: byte -> short -> int -> long -> float -> double");
        byte b = 42;
        double skipped = b;       // can skip steps
        char c = 'A';
        double charToDouble = c;
        System.out.println(skipped + " " + charToDouble);
        // byte fromChar = c;     // COMPILE ERROR — char does not widen to byte/short

        section("Constants that fit are allowed");
        final int CONSTANT = 50;
        byte fromConstant = CONSTANT;   // compiler knows 50 fits in byte
        // byte overflow = 200;          // COMPILE ERROR — doesn't fit
        System.out.println(fromConstant);

        section("Widening in method calls");
        printArea(5);       // int -> double
        printArea(5L);      // long -> double
        show(42);           // int -> long (nearest widening wins)
        show(42.0f);        // float -> double

        section("Arithmetic promotion");
        byte x = 10, y = 20;
        int sum = x + y;    // byte + byte = int
        int p = 7, q = 2;
        System.out.println("sum " + sum + ", 7/2 into double = " + (double) (p / q) + ", (double)7/2 = " + (double) p / q);

        section("The precision trap");
        long precise = 123_456_789_012_345L;
        float f = precise;
        System.out.println("long " + precise + " -> float " + f);
        int largeInt = 123_456_789;
        float fInt = largeInt;
        double dInt = largeInt;
        System.out.println("int " + largeInt + " -> float " + fInt + " (lost) -> double " + dInt + " (exact)");
        long huge = 9_999_999_999_999_999L;
        double dHuge = huge;
        System.out.println("long " + huge + " -> double " + dHuge + " -> back to long " + (long) dHuge);

        section("Upcasting objects");
        Animal animal = new Dog();
        animal.speak();
        List<Animal> animals = new ArrayList<>();
        animals.add(new Dog());
        animals.add(new Cat());
        animals.forEach(Animal::speak);
        Object obj = "Hello";
        System.out.println("Object holds a " + obj.getClass().getSimpleName());
    }

    static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }
}
