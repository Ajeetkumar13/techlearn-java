# JDK, JRE and JVM

Runnable code for the tutorial **[JDK, JRE and JVM](https://tech-learn.dev/java/introduction/jdk-jre-jvm)** on TechLearn.

## What's here

- [`WhatAmIRunning.java`](WhatAmIRunning.java): Prints which JVM is running, where the runtime is installed, and whether `javac` is available (JDK) or not (runtime only).

## Run it

Requires JDK 21 or newer. From this folder:

```bash
javac *.java
java WhatAmIRunning
```

### Output of `java WhatAmIRunning` (yours will show your own OS, paths and version)

```
JVM name     : OpenJDK 64-Bit Server VM
JVM vendor   : Ubuntu
Java version : 21.0.13.1+2-1-24.04.1-Ubuntu
Installed at : /usr/lib/jvm/java-21-openjdk-amd64
javac found  : this is a full JDK, you can compile code
```

---

Read the full explanation: https://tech-learn.dev/java/introduction/jdk-jre-jvm
