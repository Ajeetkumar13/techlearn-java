/*
 * Input and Output in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/java-input-output
 *
 * Run:  java basics/java-input-output/InputOutput.java
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class InputOutput {

    public static void main(String[] args) throws IOException {
        section("print vs println vs printf");
        System.out.print("A");
        System.out.print("B");
        System.out.println("C");
        System.out.printf("%-10s %5d%n", "Alice", 95);
        System.out.printf("%-10s %5d%n", "Bob", 87);
        System.out.println(new int[]{1, 2, 3}.getClass().getSimpleName() + " printed directly is not useful; use "
                + Arrays.toString(new int[]{1, 2, 3}));

        section("System.err");
        System.err.println("ERROR: this line goes to stderr");

        section("String.format");
        String msg = String.format("Order #%05d: %.2f", 42, 99.9);
        System.out.println(msg);

        section("Writing and reading a file (try-with-resources)");
        Path file = Files.createTempFile("techlearn-io", ".txt");
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(file))) {
            pw.println("Line one");
            pw.printf("Value: %d%n", 42);
        }
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("read: " + line);
            }
        }
        List<String> lines = Files.readAllLines(file);
        System.out.println("Files.readAllLines -> " + lines);
        Files.delete(file);

        section("Character streams in memory");
        StringWriter sw = new StringWriter();
        try (PrintWriter pw = new PrintWriter(sw)) {
            pw.print("written to a String");
        }
        try (BufferedReader br = new BufferedReader(new StringReader(sw.toString()))) {
            System.out.println(br.readLine());
        }
    }

    static void section(String title) {
        System.out.println("\n== " + title + " ==");
    }
}
