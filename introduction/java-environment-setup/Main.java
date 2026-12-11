/**
 * Final check from the environment setup tutorial.
 *   javac Main.java && java Main
 * Tutorial: https://tech-learn.dev/java/introduction/java-environment-setup
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Environment works!");
        System.out.println("Java " + Runtime.version().feature() + " from " + System.getProperty("java.home"));
    }
}
