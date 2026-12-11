/**
 * Compile, then run "javap -c CompilerOptimizations" to see what javac really did:
 *  - 60 * 60 * 24 is folded to the constant 86400
 *  - "Hello" + " " + "World" becomes one constant "Hello World"
 *  - the if (false) block is removed completely
 *  - name concatenation uses invokedynamic makeConcatWithConstants (Java 9+), not StringBuilder
 * Tutorial: https://tech-learn.dev/java/introduction/java-compilation-process
 */
public class CompilerOptimizations {

    static final boolean DEBUG = false;

    static String greet(String name) {
        return "Hello" + ", " + name + "!";
    }

    public static void main(String[] args) {
        int seconds = 60 * 60 * 24;
        String constant = "Hello" + " " + "World";

        if (DEBUG) {
            System.out.println("never runs, and is not even in the bytecode");
        }

        Integer boxed = seconds;          // autoboxing: javac inserts Integer.valueOf(...)
        int unboxed = boxed;              // unboxing:   javac inserts boxed.intValue()

        System.out.println(seconds);
        System.out.println(constant);
        System.out.println(greet("Ajeet"));
        System.out.println(unboxed);
    }
}
