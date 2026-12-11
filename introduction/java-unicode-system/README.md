# Java Unicode System

Runnable code for the tutorial **[Java Unicode System](https://tech-learn.dev/java/introduction/java-unicode-system)** on TechLearn.

## What's here

- [`UnicodeDemo.java`](UnicodeDemo.java): `char` vs code points, surrogate pairs, escapes, the `Character` class, and UTF-8 files.

## Run it

Requires JDK 21 or newer. From this folder:

```bash
javac *.java
java UnicodeDemo
```

If you see `?` instead of symbols, your terminal isn't using UTF-8. Run `java -Dstdout.encoding=UTF-8 UnicodeDemo`, and on Windows use Windows Terminal or run `chcp 65001` first.

### Output of `java UnicodeDemo`

```
omega=Ω  rupee=₹  'A' as int=65
tab:[	]  quote:["]  backslash:[\]
emoji.length()          = 2
emoji.codePointCount()  = 1
mixed.length()          = 4
mixed code points       = 3
codePoints(): [A][😀][B]
isLetter('α')=true  isLetter('中')=true  toLowerCase('Ω')=ω
getType(😀)=28 (OTHER_SYMBOL=28)
UnicodeBlock of α = GREEK
Round-trip through a UTF-8 file: Hello 世界 🌍
Default charset: UTF-8 (UTF-8 by default since Java 18)
```

---

Read the full explanation: https://tech-learn.dev/java/introduction/java-unicode-system
