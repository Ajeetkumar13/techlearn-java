# How Java Works

Runnable code for the tutorial **[How Java Works](https://tech-learn.dev/java/introduction/java-how-it-works)** on TechLearn.

## What's here

- [`HelloWorld.java`](HelloWorld.java): The program followed stage by stage in the tutorial.
- [`JitWarmup.java`](JitWarmup.java): Times the same method over 8 rounds so you can watch the JIT compiler speed it up.

## Run it

Requires JDK 21 or newer. From this folder:

```bash
javac *.java
java HelloWorld
java JitWarmup
java -Xint JitWarmup          # interpreter only: no speed-up
java -XX:+PrintCompilation JitWarmup | grep sumTo
```

Compare the normal run with `-Xint`: without the JIT every round stays slow.

### Output of `java HelloWorld`

```
Hello, World!
```

### Output of `java JitWarmup` (timings depend on your machine)

```
Round 1:   5,823 microseconds
Round 2:   1,712 microseconds
Round 3:   1,711 microseconds
Round 4:   1,749 microseconds
Round 5:   1,792 microseconds
Round 6:   1,796 microseconds
Round 7:   1,690 microseconds
Round 8:   1,736 microseconds
First round was 3x slower than the fastest round (checksum 61999920723200).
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
       0: ldc           #7                  // String Hello, World!
       2: astore_1
       3: getstatic     #9                  // Field java/lang/System.out:Ljava/io/PrintStream;
       6: aload_1
       7: invokevirtual #15                 // Method java/io/PrintStream.println:(Ljava/lang/String;)V
      10: return
}
```

---

Read the full explanation: https://tech-learn.dev/java/introduction/java-how-it-works
