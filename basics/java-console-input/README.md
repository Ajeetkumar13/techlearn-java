# Console Input — Java Example

📖 **Full tutorial:** [Console Input on TechLearn](https://tech-learn.dev/java/basics/java-console-input)

The System.console() method returns a Console object that provides direct access to the character-based console (terminal) attached to the JVM. Its primary advantage over Scanner and BufferedReader is the readPassword() method, which reads input without echoing characters to the screen — essential for collecting passwords and other sensitive data securely.

## Run it

Java 21 or newer:

```bash
java basics/java-console-input/ConsoleInput.java
```

Run it from a real terminal. Inside an IDE `System.console()` is usually `null`, so the program falls back to `Scanner`.

The program prints the result of every example, so you can compare it with the explanation in the [tutorial](https://tech-learn.dev/java/basics/java-console-input).
Lines marked `// COMPILE ERROR` are commented out on purpose. Uncomment one to see the compiler message.

---
⬅️ [All Java Basics examples](../) · 🌐 [More free Java & Spring Boot tutorials](https://tech-learn.dev)
