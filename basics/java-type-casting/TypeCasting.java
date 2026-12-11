/*
 * Type Casting in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-type-casting
 *
 * Run:  java basics/java-type-casting/TypeCasting.java
 */
public class TypeCasting {

    static class Animal { void speak() { System.out.println("..."); } }
    static class Dog extends Animal {
        @Override void speak() { System.out.println("Woof!"); }
        void fetch() { System.out.println("Fetching!"); }
    }
    static class Cat extends Animal {
        @Override void speak() { System.out.println("Meow!"); }
    }

    public static void main(String[] args) {
        section("Widening (automatic)");
        byte b = 42;
        short s = b; int i = s; long l = i; float f = l; double d = f;
        System.out.println(b + " -> " + s + " -> " + i + " -> " + l + " -> " + f + " -> " + d);
        char c = 'A';
        int charAsInt = c;
        System.out.println("'A' widened to int = " + charAsInt);

        section("Narrowing (explicit)");
        System.out.println("(int) 9.99 = " + (int) 9.99 + "  (truncated, not rounded)");
        System.out.println("(int) 123456789012L = " + (int) 123456789012L + "  (high bits lost)");
        System.out.println("(byte) 300 = " + (byte) 300);
        System.out.println("(char) -1 as int = " + (int) (char) -1);
        System.out.println("(float) 3.14159 = " + (float) 3.14159);

        section("Reference casting");
        Animal animal = new Dog();     // upcast — automatic
        animal.speak();
        Dog dog = (Dog) animal;        // downcast — safe, it really is a Dog
        dog.fetch();
        Animal cat = new Cat();
        try {
            Dog wrong = (Dog) cat;     // compiles, fails at runtime
            wrong.fetch();
        } catch (ClassCastException e) {
            System.out.println("ClassCastException: " + e.getMessage());
        }
        if (cat instanceof Dog safeDog) {   // pattern matching (Java 16+)
            safeDog.fetch();
        } else {
            System.out.println("instanceof check prevented a bad cast");
        }

        section("Numeric pitfalls");
        System.out.println("(int) 9.9999 = " + (int) 9.9999 + ", Math.round = " + Math.round(9.9999));
        System.out.println("(int) 10_000_000_000L = " + (int) 10_000_000_000L);
        System.out.println("(float) 1234567890.123456789 = " + (float) 1234567890.123456789);
        int x = 5, y = 2;
        double wrong = x / y, right = (double) x / y;
        System.out.println("5 / 2 into double = " + wrong + ", (double) 5 / 2 = " + right);

        section("String conversions (not casting)");
        System.out.println(String.valueOf(42) + " " + Integer.parseInt("42") + " " + Double.parseDouble("3.14"));
        try {
            Integer.parseInt("3.14");
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: " + e.getMessage());
        }
        char[] chars = "Hello".toCharArray();
        System.out.println(new String(chars));
    }

    static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }
}
