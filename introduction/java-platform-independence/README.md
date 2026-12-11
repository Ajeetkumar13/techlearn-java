# Platform Independence

Runnable code for the tutorial **[Platform Independence](https://tech-learn.dev/java/introduction/java-platform-independence)** on TechLearn.

## What's here

- [`App.java`](App.java): Compile once, run the same `App.class` on Windows, macOS and Linux: only the output changes.

## Run it

Requires JDK 21 or newer. From this folder:

```bash
javac *.java
java App
```

Try it: compile on one machine, copy `App.class` to another OS and run `java App` there. No recompiling.

### Output of `java App` (yours will show your own OS, paths and version)

```
Running on     : Linux
CPU arch       : amd64
JVM            : OpenJDK 64-Bit Server VM
Path separator : /   (Java picks the right one for you)
Config path    : /root/app/config.properties
```

---

Read the full explanation: https://tech-learn.dev/java/introduction/java-platform-independence
