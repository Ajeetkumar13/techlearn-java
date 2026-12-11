/*
 * Variables in Java — runnable examples
 * Full tutorial with explanations: https://tech-learn.dev/java/basics/variables
 *
 * Run:  java basics/variables/Variables.java
 */
public class Variables {

    // Instance variable — each Variables object gets its own copy
    String name = "Alice";

    // Static variable — one copy shared by ALL Variables objects
    static int totalStudents = 0;

    // Constant — static final, ALL_CAPS by convention
    static final int MAX_SPEED = 120;

    Variables() {
        totalStudents++;   // every new object bumps the shared counter
    }

    void showLocal() {
        // Local variable — only exists while this method runs
        int age = 25;
        System.out.println("Age (local): " + age);
        System.out.println("Name (instance): " + name);
    }

    public static void main(String[] args) {
        System.out.println("== Syntax: dataType variableName = value; ==");
        int score = 90;
        String city = "Dubai";
        System.out.println(score + " " + city);

        System.out.println("\n== Three kinds of variables ==");
        Variables a = new Variables();
        Variables b = new Variables();
        b.name = "Bob";            // changes only b's copy
        a.showLocal();
        b.showLocal();
        System.out.println("totalStudents (static, shared): " + Variables.totalStudents);

        System.out.println("\n== Naming rules ==");
        int firstScore = 1, FirstScore = 2, FIRSTSCORE = 3;   // case-sensitive: 3 variables
        int _count = 4, $price = 5;                          // legal starts: _ and $
        // int 1age = 30;   // COMPILE ERROR — cannot start with a digit
        // int class = 1;   // COMPILE ERROR — reserved keyword
        System.out.println(firstScore + " " + FirstScore + " " + FIRSTSCORE + " " + _count + " " + $price);
        System.out.println("MAX_SPEED constant: " + MAX_SPEED);
    }
}
