# Java Compilation Process

Runnable code for the tutorial **[Java Compilation Process](https://tech-learn.dev/java/introduction/java-compilation-process)** on TechLearn.

## What's here

- [`CompilerOptimizations.java`](CompilerOptimizations.java): Constant folding, dead code removal, autoboxing and string concatenation, all visible with `javap -c`.
- [`RuntimeErrors.java`](RuntimeErrors.java): Four errors javac cannot catch, caught at run time.
- [`compile-errors/`](compile-errors/): One failing file per compiler stage, with the real javac 21 error messages.

## Run it

Requires JDK 21 or newer. From this folder:

```bash
javac *.java
java CompilerOptimizations
java RuntimeErrors
```

In the `javap` output below, notice that `86400` and `"Hello World"` are already constants, the `if (DEBUG)` block is gone, and string concatenation uses `invokedynamic` (`makeConcatWithConstants`). javac has done this instead of `StringBuilder` since Java 9.

### Output of `java CompilerOptimizations`

```
86400
Hello World
Hello, Ajeet!
86400
```

### Output of `java RuntimeErrors`

```
Null pointer         -> NullPointerException
Array out of bounds  -> ArrayIndexOutOfBoundsException
Invalid cast         -> ClassCastException
Division by zero     -> ArithmeticException
```

### `javap -c CompilerOptimizations`

```
Compiled from "CompilerOptimizations.java"
public class CompilerOptimizations {
  static final boolean DEBUG;

  public CompilerOptimizations();
    Code:
       0: aload_0
       1: invokespecial #3                  // Method java/lang/Object."<init>":()V
       4: return

  static java.lang.String greet(java.lang.String);
    Code:
       0: aload_0
       1: invokedynamic #9,  0              // InvokeDynamic #0:makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
       6: areturn

  public static void main(java.lang.String[]);
    Code:
       0: ldc           #13                 // int 86400
       2: istore_1
       3: ldc           #14                 // String Hello World
       5: astore_2
       6: iload_1
       7: invokestatic  #16                 // Method java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
      10: astore_3
      11: aload_3
      12: invokevirtual #22                 // Method java/lang/Integer.intValue:()I
      15: istore        4
      17: getstatic     #26                 // Field java/lang/System.out:Ljava/io/PrintStream;
      20: iload_1
      21: invokevirtual #32                 // Method java/io/PrintStream.println:(I)V
      24: getstatic     #26                 // Field java/lang/System.out:Ljava/io/PrintStream;
      27: aload_2
      28: invokevirtual #38                 // Method java/io/PrintStream.println:(Ljava/lang/String;)V
      31: getstatic     #26                 // Field java/lang/System.out:Ljava/io/PrintStream;
      34: ldc           #41                 // String Ajeet
      36: invokestatic  #43                 // Method greet:(Ljava/lang/String;)Ljava/lang/String;
      39: invokevirtual #38                 // Method java/io/PrintStream.println:(Ljava/lang/String;)V
      42: getstatic     #26                 // Field java/lang/System.out:Ljava/io/PrintStream;
      45: iload         4
      47: invokevirtual #32                 // Method java/io/PrintStream.println:(I)V
      50: return
}
```

---

Read the full explanation: https://tech-learn.dev/java/introduction/java-compilation-process
