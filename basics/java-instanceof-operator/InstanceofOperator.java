/*
 * instanceof Operator in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-instanceof-operator
 *
 * Run:  java basics/java-instanceof-operator/InstanceofOperator.java
 */
public class InstanceofOperator {

    interface Flyable { }
    static class Animal { }
    static class Dog extends Animal { void fetch() { System.out.println("Fetching!"); } }
    static class Cat extends Animal { void purr() { System.out.println("Purr..."); } }
    static class Bird extends Animal implements Flyable { }

    sealed interface Shape permits Circle, Rectangle, Triangle { }
    record Circle(double radius) implements Shape { }
    record Rectangle(double w, double h) implements Shape { }
    record Triangle(double base, double height) implements Shape { }

    static double area(Shape shape) {
        return switch (shape) {          // exhaustive — no default needed
            case Circle c    -> Math.PI * c.radius() * c.radius();
            case Rectangle r -> r.w() * r.h();
            case Triangle t  -> 0.5 * t.base() * t.height();
        };
    }

    static String describe(Object obj) {
        return switch (obj) {
            case null                       -> "null value";
            case Integer i when i < 0       -> "negative int";
            case Integer i                  -> "Integer: " + i;
            case String s when s.isEmpty()  -> "empty string";
            case String s                   -> "String: " + s.toUpperCase();
            case int[] arr                  -> "int array, length " + arr.length;
            default                         -> "Other: " + obj.getClass().getSimpleName();
        };
    }

    static void process(Animal animal) {
        if (animal instanceof Dog dog) {
            dog.fetch();
        } else if (animal instanceof Cat cat) {
            cat.purr();
        }
    }

    public static void main(String[] args) {
        section("Basic instanceof");
        Object obj = "Hello";
        System.out.println((obj instanceof String) + " " + (obj instanceof Object) + " " + (obj instanceof Integer));
        Animal bird = new Bird();
        System.out.println("bird instanceof Flyable: " + (bird instanceof Flyable));

        section("null is never an instance");
        Object nothing = null;
        System.out.println("null instanceof Object: " + (nothing instanceof Object));

        section("Guarding a downcast");
        process(new Dog());
        process(new Cat());

        section("Pattern matching (Java 16+)");
        if (obj instanceof String s && s.length() > 3) {
            System.out.println("Long string: " + s);
        }
        if (!(obj instanceof String str)) {
            return;
        }
        System.out.println("str in scope after early return: " + str.length());

        section("Pattern switch (Java 21+)");
        for (Object o : new Object[]{-5, 7, "", "java", new int[3], 2.5, null}) {
            System.out.println(describe(o));
        }
        System.out.printf("areas: %.2f %.2f %.2f%n", area(new Circle(1)), area(new Rectangle(2, 3)), area(new Triangle(4, 5)));

        section("instanceof vs getClass() vs isInstance()");
        Animal dog = new Dog();
        System.out.println("dog instanceof Animal: " + (dog instanceof Animal));
        System.out.println("dog.getClass() == Animal.class: " + (dog.getClass() == Animal.class));
        Class<?> type = String.class;
        System.out.println("String.class.isInstance(\"Hi\"): " + type.isInstance("Hi") + ", isInstance(42): " + type.isInstance(42));
    }

    static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }
}
