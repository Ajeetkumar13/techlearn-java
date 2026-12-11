# Java Execution Flow

Runnable code for the tutorial **[Java Execution Flow](https://tech-learn.dev/java/introduction/java-execution-flow)** on TechLearn.

## What's here

- [`ExecutionFlow.java`](ExecutionFlow.java): Static initialization, the class loader chain, `main()` arguments, `System.exit` and shutdown hooks.

## Run it

Requires JDK 21 or newer. From this folder:

```bash
javac *.java
java ExecutionFlow Alice 30
java ExecutionFlow fail          # exits with status 1
java -Xlog:class+load ExecutionFlow | grep ExecutionFlow
```

On Java 9+ `-verbose:class` (same as `-Xlog:class+load`) prints lines like `[0.031s][info][class,load] ExecutionFlow source: file:/...`.

### Output of `java ExecutionFlow`

```
1. Static initializer: runs once, when the class is initialized, before main()
2. main() started on thread: main
3. Class loader chain for this class:
   - app
   - platform
   - bootstrap (built into the JVM, shown as null)
4. Command-line arguments: 2
   args[0] = Alice
   args[1] = 30
5. main() returning normally (exit status 0)
6. Shutdown hook: JVM is exiting, clean up here
```

---

Read the full explanation: https://tech-learn.dev/java/introduction/java-execution-flow
