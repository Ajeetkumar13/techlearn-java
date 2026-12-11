# Common first-program errors

These files are **meant to fail**, so you can see each error for yourself.
They end in `.java.txt` so the automated build skips them.
To try one, copy it and remove `.txt`, then run `javac` on it.

| File | What's wrong | Error you will see |
|---|---|---|
| `MissingSemicolon.java.txt` | no `;` after `println(...)` | `error: ';' expected` |
| `CurlyQuotes.java.txt` | “curly” quotes pasted from Word or a website | `error: illegal character: '“'` |
| `helloworld.java.txt` | public class `HelloWorld` saved as `helloworld.java` | `error: class HelloWorld is public, should be declared in a file named HelloWorld.java` |

Running with the extension (`java HelloWorld.class`) fails at run time instead:

```
Error: Could not find or load main class HelloWorld.class
Caused by: java.lang.ClassNotFoundException: HelloWorld.class
```

Fix: `java HelloWorld`, with no extension.
