/*
 * Narrowing Casting in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-narrowing-casting
 *
 * Run:  java basics/java-narrowing-casting/NarrowingCasting.java
 */
import java.math.BigDecimal;
import java.math.RoundingMode;

public class NarrowingCasting {

    sealed interface Animal permits Dog, Cat { }
    record Dog(String name) implements Animal { void fetch() { System.out.println(name + " is fetching!"); } }
    record Cat(String name) implements Animal { void speak() { System.out.println(name + " says Meow!"); } }

    public static void main(String[] args) {
        section("Syntax: (targetType) value");
        double d = 9.99;
        System.out.println((float) d + " " + (long) d + " " + (int) d + " " + (short) d + " " + (byte) d);

        section("Decimal truncation (toward zero)");
        for (double v : new double[]{9.1, 9.5, 9.9, -9.9}) {
            System.out.println("(int) " + v + " = " + (int) v);
        }
        System.out.println("Math.round(9.5) = " + Math.round(9.5) + ", Math.round(-9.5) = " + Math.round(-9.5));
        System.out.println("floor(9.9) = " + (int) Math.floor(9.9) + ", ceil(9.1) = " + (int) Math.ceil(9.1));

        section("Overflow wraps around");
        for (int v : new int[]{127, 128, 255, 256, 300}) {
            System.out.println("(byte) " + v + " = " + (byte) v);
        }
        System.out.println("(short) 40000 = " + (short) 40000);
        System.out.println("(int) 10_000_000_000L = " + (int) 10_000_000_000L);
        try {
            Math.toIntExact(10_000_000_000L);
        } catch (ArithmeticException e) {
            System.out.println("Math.toIntExact throws: " + e.getMessage());
        }

        section("double -> float");
        System.out.println((float) 3.141592653589793 + " " + (float) Double.MIN_VALUE + " " + (float) Double.MAX_VALUE);

        section("char narrowing (char is unsigned)");
        System.out.println("(char) 70000 as int = " + (int) (char) 70000);
        System.out.println("(char) -1 as int = " + (int) (char) -1);
        System.out.println("(byte) '\\u0100' = " + (byte) 'Ā');
        System.out.println("(short) '\\uFF00' = " + (short) '＀');

        section("Downcasting objects");
        Animal unknown = new Dog("Rex");
        if (unknown instanceof Dog dog) dog.fetch();
        Animal other = new Cat("Tom");
        switch (other) {                     // Java 21 pattern switch, exhaustive over sealed type
            case Dog dog -> dog.fetch();
            case Cat cat -> cat.speak();
        }

        section("Safe narrowing patterns");
        long value = 300;
        if (value < Byte.MIN_VALUE || value > Byte.MAX_VALUE) {
            System.out.println(value + " is out of byte range — not casting");
        }
        int clamped = Math.max(Byte.MIN_VALUE, Math.min(Byte.MAX_VALUE, 300));
        System.out.println("clamped 300 to byte = " + (byte) clamped);
        int rounded = new BigDecimal("9.876").setScale(0, RoundingMode.HALF_UP).intValue();
        System.out.println("BigDecimal 9.876 HALF_UP -> " + rounded);
    }

    static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }
}
