/**
 * "Taking it further": printing different kinds of values.
 * Tutorial: https://tech-learn.dev/java/introduction/java-first-program
 */
public class PrintingDemo {
    public static void main(String[] args) {

        // Print a string
        System.out.println("Hello, World!");

        // Print a number
        System.out.println(42);

        // Print a decimal
        System.out.println(3.14);

        // Print the result of an expression
        System.out.println(10 + 20);     // prints 30

        // Print without a new line (print vs println)
        System.out.print("Hello, ");
        System.out.print("World!");
        System.out.println();            // just a newline

        // Print multiple values using concatenation
        String name = "Alice";
        int age = 25;
        System.out.println("Name: " + name + ", Age: " + age);

        // Command-line arguments: java PrintingDemo Ajeet
        if (args.length > 0) {
            System.out.println("You passed: " + args[0]);
        }
    }
}
