# Bytecode

Runnable code for the tutorial **[Bytecode](https://tech-learn.dev/java/introduction/java-bytecode)** on TechLearn.

## What's here

- [`HelloWorld.java`](HelloWorld.java): The `a + b` example whose bytecode the tutorial walks through.
- [`ClassFileInspector.java`](ClassFileInspector.java): Reads the `0xCAFEBABE` magic number and class file version straight from a compiled `.class` file.

## Run it

Requires JDK 21 or newer. From this folder:

```bash
javac *.java
java ClassFileInspector
java HelloWorld
```

### Output of `java ClassFileInspector`

```
Magic number : 0xCAFEBABE
Major version: 65  (= Java 21)
Minor version: 0
```

### Output of `java HelloWorld`

```
30
```

### `javap -c HelloWorld`

```
Compiled from "HelloWorld.java"
public class HelloWorld {
  public HelloWorld();
    Code:
       0: aload_0
       1: invokespecial #1                  // Method java/lang/Object."<init>":()V
       4: return

  public static void main(java.lang.String[]);
    Code:
       0: bipush        10
       2: istore_1
       3: bipush        20
       5: istore_2
       6: iload_1
       7: iload_2
       8: iadd
       9: istore_3
      10: getstatic     #7                  // Field java/lang/System.out:Ljava/io/PrintStream;
      13: iload_3
      14: invokevirtual #13                 // Method java/io/PrintStream.println:(I)V
      17: return
}
```

---

Read the full explanation: https://tech-learn.dev/java/introduction/java-bytecode
