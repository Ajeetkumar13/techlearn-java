# Setting JAVA_HOME

Runnable code for the tutorial **[Setting JAVA_HOME](https://tech-learn.dev/java/introduction/java-home-setup)** on TechLearn.

## What's here

- [`CheckJavaHome.java`](CheckJavaHome.java): Detects the common JAVA_HOME mistakes: not set, pointing at `bin`, pointing at a runtime without `javac`, or a different Java than the one on your PATH.

## Run it

Requires JDK 21 or newer. From this folder:

```bash
javac *.java
java CheckJavaHome
```

### Output of `java CheckJavaHome` (yours will show your own OS, paths and version)

```
JAVA_HOME           : /usr/lib/jvm/java-21-openjdk-amd64
Java running this   : /usr/lib/jvm/java-21-openjdk-amd64
OK: JAVA_HOME points at a JDK and matches the java on your PATH.
```

---

Read the full explanation: https://tech-learn.dev/java/introduction/java-home-setup
