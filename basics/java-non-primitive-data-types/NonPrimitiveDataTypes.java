/*
 * Non-Primitive (Reference) Data Types in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-non-primitive-data-types
 *
 * Run:  java basics/java-non-primitive-data-types/NonPrimitiveDataTypes.java
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class NonPrimitiveDataTypes {

    // ── Class ────────────────────────────────────────────────────────
    static class BankAccount {
        private final String accountNumber;
        private final String owner;
        private double balance;

        BankAccount(String accountNumber, String owner, double initialBalance) {
            this.accountNumber = accountNumber;
            this.owner = owner;
            this.balance = initialBalance;
        }

        void deposit(double amount) {
            if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
            balance += amount;
        }

        void withdraw(double amount) {
            if (amount > balance) throw new IllegalStateException("Insufficient funds");
            balance -= amount;
        }

        double getBalance() { return balance; }

        @Override
        public String toString() {
            return "BankAccount[" + accountNumber + ", owner=" + owner + ", balance=" + balance + "]";
        }
    }

    // ── Interface ────────────────────────────────────────────────────
    interface Drawable {
        void draw();
        default String getDescription() { return "A drawable shape"; }
    }

    static class Circle implements Drawable {
        private final double radius;
        Circle(double radius) { this.radius = radius; }
        public void draw() { System.out.println("Drawing circle with radius " + radius); }
    }

    static class Square implements Drawable {
        private final double side;
        Square(double side) { this.side = side; }
        public void draw() { System.out.println("Drawing square with side " + side); }
    }

    // ── Enum ─────────────────────────────────────────────────────────
    enum Direction { NORTH, SOUTH, EAST, WEST }

    enum Planet {
        MERCURY(3.303e+23, 2.4397e6),
        EARTH(5.976e+24, 6.37814e6);

        private final double mass, radius;
        Planet(double mass, double radius) { this.mass = mass; this.radius = radius; }
        double surfaceGravity() { return 6.67300E-11 * mass / (radius * radius); }
    }

    // ── Record (Java 16+) ────────────────────────────────────────────
    record Point(int x, int y) { }

    record Disc(double radius) {
        Disc {
            if (radius <= 0) throw new IllegalArgumentException("Radius must be positive");
        }
        double area() { return Math.PI * radius * radius; }
    }

    public static void main(String[] args) {
        section("String");
        String original = "  Hello, World!  ";
        System.out.println("[" + original.trim() + "] [" + original.toUpperCase() + "] original unchanged: [" + original + "]");
        String s = "Hello, Java!";
        System.out.println(s.length() + " " + s.charAt(0) + " " + s.indexOf("Java") + " " + s.substring(7, 11)
                + " " + Arrays.toString(s.split(", ")));
        String a = new String("Alice"), b = new String("Alice");
        System.out.println("new String: == " + (a == b) + ", equals " + a.equals(b));
        String x = "Alice", y = "Alice";
        System.out.println("literals (pooled): == " + (x == y));
        String status = null;
        System.out.println("\"ACTIVE\".equals(null) is safe: " + "ACTIVE".equals(status));

        section("StringBuilder");
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(", World");
        System.out.println(sb);
        sb.insert(5, " there");
        System.out.println(sb);
        sb.delete(5, 11);
        System.out.println(sb);
        System.out.println(sb.reverse());

        section("Arrays");
        int[] scores = {95, 87, 76, 91, 88};
        System.out.println("first " + scores[0] + ", length " + scores.length);
        try {
            scores[5] = 100;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("scores[5] -> " + e.getClass().getSimpleName());
        }
        int[][] grid = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("grid[1][2] = " + grid[1][2]);
        Arrays.sort(scores);
        System.out.println("sorted " + Arrays.toString(scores) + ", copyOf 3 " + Arrays.toString(Arrays.copyOf(scores, 3)));

        section("Classes");
        BankAccount acc1 = new BankAccount("ACC001", "Alice", 1000.0);
        acc1.deposit(250.0);
        acc1.withdraw(100.0);
        System.out.println(acc1);
        BankAccount ref2 = acc1;          // same object, two references
        ref2.deposit(500.0);
        System.out.println("via acc1 after deposit through ref2: " + acc1.getBalance());

        section("Interfaces");
        List<Drawable> shapes = new ArrayList<>();
        shapes.add(new Circle(3.0));
        shapes.add(new Square(4.0));
        shapes.forEach(Drawable::draw);
        System.out.println(shapes.get(0).getDescription());

        section("Enums");
        Direction dir = Direction.NORTH;
        switch (dir) {
            case NORTH -> System.out.println("Going north");
            case SOUTH -> System.out.println("Going south");
            case EAST  -> System.out.println("Going east");
            case WEST  -> System.out.println("Going west");
        }
        System.out.printf("Earth gravity: %.3f m/s²%n", Planet.EARTH.surfaceGravity());
        System.out.println(Arrays.toString(Direction.values()) + " ordinal(NORTH)=" + Direction.NORTH.ordinal());

        section("Records");
        Point p1 = new Point(3, 4), p2 = new Point(3, 4);
        System.out.println(p1 + " x=" + p1.x() + " equals p2? " + p1.equals(p2));
        System.out.printf("Disc area: %.3f%n", new Disc(5.0).area());

        section("Wrapper classes");
        Integer boxed = 42;
        int unboxed = boxed;
        List<Integer> numbers = new ArrayList<>(List.of(1, 2));
        System.out.println(boxed + " " + unboxed + " " + numbers + " " + Integer.toBinaryString(255) + " " + Integer.toHexString(255));
        Integer c127a = 127, c127b = 127, c128a = 128, c128b = 128;
        System.out.println("127 == 127: " + (c127a == c127b) + " (cached)");
        System.out.println("128 == 128: " + (c128a == c128b) + " (outside cache)");
        System.out.println("128 equals 128: " + c128a.equals(c128b));

        section("null and Optional");
        String nothing = null;
        try {
            nothing.length();
        } catch (NullPointerException e) {
            System.out.println("NPE message: " + e.getMessage());
        }
        Optional<String> maybeName = Optional.ofNullable(nothing);
        System.out.println(maybeName.orElse("Unknown") + " " + maybeName.map(String::toUpperCase).orElse("UNKNOWN"));
        System.out.println("Objects.toString(null, \"default\") = " + Objects.toString(nothing, "default"));
    }

    static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }
}
