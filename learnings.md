# Learnings

## Q01 – Hello World

**What I asked**
- Do implementations need to go in a `src` folder? Is it created by default?
- How do I make my file runnable, and is it correct?
- What does `javac` do?
- What should go in `.gitignore`?

**What I learnt**
- Java doesn't require `src`. IntelliJ's New Project wizard creates it, but opening an existing folder doesn't. To get the ▶ run button, the folder has to be marked as a **Sources Root**.
- A program starts at exactly `public static void main(String[] args)`. Without it, there's nothing to run.
- `void` means a method returns nothing. Declaring `String` without a `return` causes `missing return statement`, and `main` must be `void` anyway.
- A file in `src/answers/` needs `package answers;` at the top.
- Method names are lowerCamelCase. A method with the same name as its class looks like a constructor.
- `javac` compiles `.java` source into `.class` bytecode, and `java` runs it on the JVM. `java File.java` does both in one step for single files.
- Build output (`out/`, `*.class`) and `.DS_Store` belong in `.gitignore`.
