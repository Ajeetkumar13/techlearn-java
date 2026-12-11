/*
 * printf() in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-printf
 *
 * Run:  java basics/java-printf/Printf.java
 */
public class Printf {

    public static void main(String[] args) {
        section("Conversions");
        System.out.printf("%s | %S | %c | %d | %o | %x | %X%n", "Hello", "Hello", 'A', 42, 42, 255, 255);
        System.out.printf("%f | %e | %g | %b | 100%%%n", 3.14159, 123456.789, 123456.789, true);

        section("Flags");
        System.out.printf("'%10d' '%-10d' '%010d'%n", 42, 42, 42);
        System.out.printf("'%+d' '% d' '%,d' '%(d' '%#x' '%#o'%n", 42, 42, 1234567, -42, 255, 42);

        section("Width and precision");
        System.out.printf("'%.2f' '%8.2f' '%-8.2f' '%08.2f'%n", 3.14159, 3.14159, 3.14159, 3.14159);
        System.out.printf("'%.5s' '%10.5s'%n", "Hello World", "Hello World");

        section("Aligned table");
        System.out.printf("%-15s %6s %8s%n", "Product", "Qty", "Price");
        System.out.printf("%-15s %6s %8s%n", "-".repeat(15), "-".repeat(6), "-".repeat(8));
        System.out.printf("%-15s %6d %8.2f%n", "Apple", 50, 0.99);
        System.out.printf("%-15s %6d %8.2f%n", "Orange", 30, 1.49);
        System.out.printf("%-15s %6d %8.2f%n", "Banana", 100, 0.59);

        section("Common patterns");
        double price = 1234567.891;
        System.out.printf("Price: $%,.2f%n", price);
        System.out.printf("Price: $%,15.2f%n", price);      // flags (,) go BEFORE width
        System.out.printf("Success rate: %.1f%%%n", 0.8675 * 100);
        System.out.printf("Order #%08d  INV-%05d%n", 42, 42);
        System.out.printf("Colour: #%02X%02X%02X%n", 255, 128, 0);
        System.out.printf("Profit: %(,.2f  Loss: %(,.2f%n", 5000.00, -5000.00);

        section("Invoice report");
        Object[][] items = {
                {"Spring Boot Guide", 2, 29.99},
                {"Java Complete Ref", 1, 49.99},
                {"Design Patterns", 3, 34.99},
        };
        System.out.printf("%-20s %6s %10s %10s%n", "Item", "Qty", "Unit", "Total");
        double grandTotal = 0;
        for (Object[] item : items) {
            double total = (int) item[1] * (double) item[2];
            grandTotal += total;
            System.out.printf("%-20s %6d %10.2f %10.2f%n", item[0], item[1], item[2], total);
        }
        System.out.printf("%-20s %17s %10.2f%n", "TOTAL", "", grandTotal);

        section("String.format and formatted()");
        System.out.println(String.format("Name: %-10s Score: %3d", "Alice", 95));
        System.out.println("Score: %d".formatted(95));
    }

    static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }
}
