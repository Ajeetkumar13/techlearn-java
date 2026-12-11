/**
 * Walks through the execution flow from the tutorial: class loaders,
 * static initialization, main() arguments, and shutdown hooks.
 *
 *   java ExecutionFlow.java Alice 30
 *   java ExecutionFlow.java fail        (exits with status 1)
 *
 * Tutorial: https://tech-learn.dev/java/introduction/java-execution-flow
 */
public class ExecutionFlow {

    static {
        System.out.println("1. Static initializer: runs once, when the class is initialized, before main()");
    }

    public static void main(String[] args) {
        System.out.println("2. main() started on thread: " + Thread.currentThread().getName());

        System.out.println("3. Class loader chain for this class:");
        ClassLoader loader = ExecutionFlow.class.getClassLoader();
        while (loader != null) {
            System.out.println("   - " + loader.getName());
            loader = loader.getParent();
        }
        System.out.println("   - bootstrap (built into the JVM, shown as null)");

        System.out.println("4. Command-line arguments: " + args.length);
        for (int i = 0; i < args.length; i++) {
            System.out.println("   args[" + i + "] = " + args[i]);
        }

        Runtime.getRuntime().addShutdownHook(new Thread(() ->
                System.out.println("6. Shutdown hook: JVM is exiting, clean up here")));

        if (args.length > 0 && args[0].equals("fail")) {
            System.out.println("5. Calling System.exit(1)");
            System.exit(1);
        }
        System.out.println("5. main() returning normally (exit status 0)");
    }
}
