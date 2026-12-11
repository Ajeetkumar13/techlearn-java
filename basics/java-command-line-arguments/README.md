# Command Line Arguments — Java Example

📖 **Full tutorial:** [Command Line Arguments on TechLearn](https://tech-learn.dev/java/basics/java-command-line-arguments)

Command line arguments are values passed to a Java program when it is launched from the terminal. They are received as the String[] args parameter of the main method. Every argument is a String regardless of the intended type — numeric and boolean arguments must be parsed manually. Command line arguments allow the same program to behave differently based on inputs provided at launch time without recompilation.

## Run it

Java 21 or newer:

```bash
java basics/java-command-line-arguments/CommandLineArguments.java --host myserver.com --port 9090 --debug
```

The program prints the result of every example, so you can compare it with the explanation in the [tutorial](https://tech-learn.dev/java/basics/java-command-line-arguments).
Lines marked `// COMPILE ERROR` are commented out on purpose. Uncomment one to see the compiler message.

---
⬅️ [All Java Basics examples](../) · 🌐 [More free Java & Spring Boot tutorials](https://tech-learn.dev)
