/**
 * Compile this, then run "javap -c HelloWorld" to see the exact bytecode
 * shown in the tutorial.
 * Tutorial: https://tech-learn.dev/java/introduction/java-bytecode
 */
public class HelloWorld {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int sum = a + b;
        System.out.println(sum);
    }
}
