import java.io.IOException;
import java.io.Serializable;

/**
 * At least one working example of each keyword group from the tutorial.
 * Tutorial: https://tech-learn.dev/java/introduction/java-keywords
 */
public class KeywordsDemo {

    // ── Class and object keywords ──
    interface Flyable { String fly(); }

    abstract static class Animal {
        protected String name;                        // access modifier: protected
        Animal(String name) { this.name = name; }    // this: current object
        abstract String sound();
    }

    static final class Bird extends Animal implements Flyable {   // final, extends, implements
        Bird(String name) { super(name); }                       // super: parent constructor
        String sound() { return "tweet"; }
        public String fly() { return name + " is flying"; }
    }

    enum Season { SPRING, SUMMER, AUTUMN, WINTER }
    record Point(int x, int y) { }

    // ── Exception keywords ──
    static class InsufficientFundsException extends Exception {
        InsufficientFundsException(String message) { super(message); }
    }

    static void withdraw(double balance, double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Need " + amount + " but only have " + balance);
        }
    }

    // ── Threading / serialization keywords ──
    static class Session implements Serializable {
        String user = "asha";
        transient String password = "secret";        // transient: skipped during serialization
    }

    private static volatile boolean running = true;   // volatile: visible across threads
    private static int counter = 0;

    static synchronized void increment() { counter++; }  // synchronized: one thread at a time

    public static void main(String[] args) throws Exception {
        // Primitive types
        byte b = 127; short s = 32_000; int i = 2_000_000; long l = 9_000_000_000L;
        float f = 3.14f; double d = 3.14159265; char c = 'A'; boolean flag = true;
        System.out.println("Primitives: " + b + " " + s + " " + i + " " + l + " " + f + " " + d + " " + c + " " + flag);

        // Control flow
        int score = 85;
        String grade;
        if (score >= 90) grade = "A";
        else if (score >= 80) grade = "B";
        else grade = "C";
        System.out.println("Grade: " + grade);

        StringBuilder loop = new StringBuilder();
        for (int n = 0; n < 10; n++) {
            if (n == 5) continue;
            if (n == 8) break;
            loop.append(n);
        }
        System.out.println("continue/break: " + loop);   // 0123467

        // switch (classic and arrow forms)
        Season season = Season.SUMMER;
        switch (season) {
            case SUMMER:
                System.out.println("switch: hot");
                break;
            default:
                System.out.println("switch: not summer");
        }

        // Objects
        Animal animal = new Bird("Tweety");             // new
        if (animal instanceof Bird bird) {               // instanceof with pattern (Java 16+)
            System.out.println(bird.fly() + ", says " + bird.sound());
        }
        System.out.println("record: " + new Point(3, 4));

        // Exceptions
        try {
            withdraw(100, 500);
        } catch (InsufficientFundsException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("finally always runs");
        }

        // Threads
        Thread t1 = new Thread(() -> { for (int n = 0; n < 1000; n++) increment(); });
        Thread t2 = new Thread(() -> { for (int n = 0; n < 1000; n++) increment(); });
        t1.start(); t2.start(); t1.join(); t2.join();
        running = false;
        System.out.println("synchronized counter = " + counter + " (always 2000)");

        // assert only runs with: java -ea KeywordsDemo
        assert counter == 2000 : "counter must be 2000";

        // goto and const are reserved but unusable; labeled break replaces goto:
        outer:
        for (int x = 0; x < 5; x++) {
            for (int y = 0; y < 5; y++) {
                if (y == 3) break outer;
            }
        }
        System.out.println("labeled break exited both loops");
    }

    // native would look like this (implemented in C via JNI), so it is only shown in a comment:
    // native void nativeMethod();

    @SuppressWarnings("unused")
    private static void readFile(String path) throws IOException { }   // throws: declares a checked exception
}
