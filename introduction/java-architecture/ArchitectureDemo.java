import java.lang.ref.WeakReference;

/**
 * Makes the JVM architecture visible: class loaders, lazy loading and static
 * initialization, stack vs heap, and the garbage collector.
 * Tutorial: https://tech-learn.dev/java/introduction/java-architecture
 */
public class ArchitectureDemo {

    static class LazyLoaded {
        static {                                   // runs in the Initialization phase
            System.out.println("   [LazyLoaded static block ran: class initialized on first use]");
        }
        static int value = 42;
    }

    public static void main(String[] args) {
        // ── Class loaders ──
        System.out.println("1. Class loaders");
        System.out.println("   String loaded by   : " + loaderName(String.class.getClassLoader()));
        System.out.println("   java.sql loaded by : " + loaderName(java.sql.Connection.class.getClassLoader()));
        System.out.println("   This class loaded by: " + loaderName(ArchitectureDemo.class.getClassLoader()));

        // ── Lazy loading + initialization ──
        System.out.println("2. Lazy loading");
        System.out.println("   Before touching LazyLoaded...");
        System.out.println("   LazyLoaded.value = " + LazyLoaded.value);

        // ── Stack vs heap ──
        System.out.println("3. Stack vs heap");
        int localNumber = 7;                       // primitive local: lives in this method's stack frame
        StringBuilder onHeap = new StringBuilder("objects live on the heap");
        System.out.println("   local int = " + localNumber + ", object says: " + onHeap);
        System.out.println("   recursion depth before StackOverflowError: " + measureStackDepth());

        // ── Heap size and garbage collection ──
        System.out.println("4. Garbage collection");
        Runtime rt = Runtime.getRuntime();
        System.out.printf("   Max heap: %d MB%n", rt.maxMemory() / (1024 * 1024));

        WeakReference<byte[]> ref = new WeakReference<>(new byte[10 * 1024 * 1024]); // 10 MB, no strong reference
        for (int i = 0; i < 10 && ref.get() != null; i++) {
            System.gc();                           // a request, not a command; usually honored
        }
        System.out.println("   10 MB array collected after it became unreachable: " + (ref.get() == null));
    }

    private static int depth = 0;

    private static int measureStackDepth() {
        depth = 0;
        try {
            recurse();
        } catch (StackOverflowError e) {
            // each call added a frame to this thread's stack until it ran out of space
        }
        return depth;
    }

    private static void recurse() {
        depth++;
        recurse();
    }

    private static String loaderName(ClassLoader loader) {
        return loader == null ? "bootstrap class loader" : loader.getName() + " class loader";
    }
}
