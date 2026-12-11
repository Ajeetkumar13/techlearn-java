# Compile-time errors, one per compiler stage

These files are **meant to fail** (they end in `.java.txt` so the automated build skips them).
Copy one, drop the `.txt`, and run `javac` to see the error. Output below is from javac 21.

| File | Stage | javac 21 says |
|---|---|---|
| `LexerError.java.txt` | Lexical analysis | `error: illegal underscore` |
| `ParserError.java.txt` | Syntax analysis | `error: illegal start of expression` |
| `SemanticError.java.txt` | Semantic analysis | `error: incompatible types: String cannot be converted to int` and `error: cannot find symbol` |
