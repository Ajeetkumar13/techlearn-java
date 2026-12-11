# Java Editions (Java SE, EE, ME)

Runnable code for the tutorial **[Java Editions (Java SE, EE, ME)](https://tech-learn.dev/java/introduction/java-editions)** on TechLearn.

## What's here

- [`EditionCheck.java`](EditionCheck.java): Shows that a plain JDK is Java SE: `java.*` modules are there, Jakarta EE APIs are not.

## Run it

Requires JDK 21 or newer. From this folder:

```bash
javac *.java
java EditionCheck
```

### Output of `java EditionCheck` (yours will show your own OS, paths and version)

```
Java version : 21.0.13.1
Vendor       : Ubuntu
Runtime name : OpenJDK Runtime Environment
java.* modules in this runtime: 21
Has java.sql (part of Java SE)?        true
Has java.net.http (part of Java SE)?   true
Has jakarta.servlet (Jakarta EE)?      false
Has jakarta.persistence (Jakarta EE)?  false
```

---

Read the full explanation: https://tech-learn.dev/java/introduction/java-editions
