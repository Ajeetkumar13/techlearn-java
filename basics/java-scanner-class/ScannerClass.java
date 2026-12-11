/*
 * Scanner Class in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-scanner-class
 *
 * Run:  java basics/java-scanner-class/ScannerClass.java
 * Piped:  printf "Alice\n30\n1.68\n" | java basics/java-scanner-class/ScannerClass.java
 */
import java.util.Scanner;

public class ScannerClass {

    public static void main(String[] args) {
        section("Scanner reading from a String");
        try (Scanner sc = new Scanner("10 20 30 40 50")) {
            int sum = 0;
            while (sc.hasNextInt()) sum += sc.nextInt();
            System.out.println("Sum: " + sum);
        }

        section("Custom delimiter (CSV)");
        try (Scanner csv = new Scanner("Alice,30,Engineer").useDelimiter(",")) {
            System.out.printf("%s (%d) - %s%n", csv.next(), csv.nextInt(), csv.next());
        }

        section("The nextLine() after nextInt() problem");
        try (Scanner bug = new Scanner("25\nAlice Smith\n")) {
            int age = bug.nextInt();
            String name = bug.nextLine();          // reads the leftover "\n"
            System.out.println("without fix: age=" + age + ", name='" + name + "'");
        }
        try (Scanner fixed = new Scanner("25\nAlice Smith\n")) {
            int age = fixed.nextInt();
            fixed.nextLine();                      // consume the leftover newline
            String name = fixed.nextLine();
            System.out.println("with fix:    age=" + age + ", name='" + name + "'");
        }

        section("Validated input loop");
        try (Scanner input = new Scanner("abc 4.5 42")) {
            while (input.hasNext()) {
                if (input.hasNextInt()) {
                    System.out.println("valid int: " + input.nextInt());
                    break;
                }
                System.out.println("not an int, skipping: " + input.next());
            }
        }

        section("Keyboard input (System.in)");
        // Not closed on purpose: closing a Scanner on System.in closes System.in for the whole program.
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter your name: ");
        if (!keyboard.hasNextLine()) {
            System.out.println("\n(no input — try the piped command in the header comment)");
            return;
        }
        String name = keyboard.nextLine();
        System.out.print("Enter your age: ");
        int age = keyboard.hasNextInt() ? keyboard.nextInt() : 0;
        System.out.print("Enter your height (m): ");
        double height = keyboard.hasNextDouble() ? keyboard.nextDouble() : 0.0;
        System.out.printf("%nHello %s, age %d, height %.2f m%n", name, age, height);
    }

    static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }
}
