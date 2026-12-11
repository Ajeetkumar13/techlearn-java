# Uses of Java

Runnable code for the tutorial **[Uses of Java](https://tech-learn.dev/java/introduction/java-uses)** on TechLearn.

## What's here

- [`TinyApiServer.java`](TinyApiServer.java): A JSON API built with only the JDK (`com.sun.net.httpserver`), the same idea Spring Boot uses at scale.

## Run it

Requires JDK 21 or newer. From this folder:

```bash
javac *.java
java TinyApiServer --once
```

Run it without arguments to keep the server running, then open <http://localhost:8080/api/hello?name=Ajeet> in your browser. `--once` starts the server, calls it once and stops (used by the automated build).

### Output of `java TinyApiServer`

```
Listening on http://localhost:8080/api/hello  (Ctrl+C to stop)
Response: {"message": "Hello, TechLearn!"}
```

---

Read the full explanation: https://tech-learn.dev/java/introduction/java-uses
