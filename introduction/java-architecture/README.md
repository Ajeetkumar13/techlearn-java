# Java Architecture

Runnable code for the tutorial **[Java Architecture](https://tech-learn.dev/java/introduction/java-architecture)** on TechLearn.

## What's here

- [`ArchitectureDemo.java`](ArchitectureDemo.java): Class loaders, lazy loading and static initialization, stack vs heap, and garbage collection made visible.

## Run it

Requires JDK 21 or newer. From this folder:

```bash
javac *.java
java ArchitectureDemo
```

### Output of `java ArchitectureDemo` (yours will show your own OS, paths and version)

```
1. Class loaders
   String loaded by   : bootstrap class loader
   java.sql loaded by : platform class loader
   This class loaded by: app class loader
2. Lazy loading
   Before touching LazyLoaded...
   [LazyLoaded static block ran: class initialized on first use]
   LazyLoaded.value = 42
3. Stack vs heap
   local int = 7, object says: objects live on the heap
   recursion depth before StackOverflowError: 10731
4. Garbage collection
   Max heap: 1536 MB
   10 MB array collected after it became unreachable: true
```

---

Read the full explanation: https://tech-learn.dev/java/introduction/java-architecture
