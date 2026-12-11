/*
 * Console Input in Java (System.console, readPassword) — runnable example
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-console-input
 *
 * Run from a real terminal (System.console() is null inside most IDEs):
 *   java basics/java-console-input/ConsoleInput.java
 */
import java.io.Console;
import java.util.Arrays;
import java.util.Scanner;

public class ConsoleInput {

    private static final int MAX_ATTEMPTS = 3;
    private static final String VALID_USER = "admin";
    private static final char[] VALID_PASS = "p@ssw0rd".toCharArray();   // demo only — store hashes in real apps

    public static void main(String[] args) {
        Console console = System.console();
        if (console == null) {
            System.out.println("No console attached (IDE or piped input). Falling back to Scanner.");
            System.out.println("Run this from a terminal to see readPassword() hide your typing.");
            System.out.print("Your name: ");
            Scanner sc = new Scanner(System.in);
            System.out.println(sc.hasNextLine() ? "Hello, " + sc.nextLine() : "(no input)");
            return;
        }

        console.printf("=== Secure Login (try admin / p@ssw0rd) ===%n%n");
        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            String username = console.readLine("Username: ");
            char[] password = console.readPassword("Password: ");   // not echoed
            try {
                if (VALID_USER.equals(username) && Arrays.equals(VALID_PASS, password)) {
                    console.printf("%nLogin successful. Welcome, %s!%n", username);
                    return;
                }
                int remaining = MAX_ATTEMPTS - attempt;
                console.printf(remaining > 0
                        ? "Invalid credentials. %d attempt(s) remaining.%n%n"
                        : "Too many failed attempts.%n", remaining);
            } finally {
                Arrays.fill(password, '\0');   // wipe the password from memory
            }
        }
    }
}
