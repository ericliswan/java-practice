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

## Q02 – About Me

**What I asked**
- I think I messed up my About Me program. Can you help me through it?
- I don't fully understand the static vs. non-static error.
- How do I do a new line in Java (like `\n` in Python)?
- What do I do about the decompiled `.class` files?
- Why isn't the IntelliJ run button lighting up?

**What I learnt**
- Every piece joined into a string needs a `+` between it and the next piece. One missing `+` can cause several confusing errors on the same line.
- Variables declared outside `main` are fields that belong to an object. `main` is `static` (no object exists), so it can't use them. For now, declare variables inside `main`.
- In Python terms: a field is like `self.name`. You need an object (`Q02AboutMe()`) before you can read it.
- `+` joins strings exactly as written, so spaces go inside the quotes (`"My name is "`).
- A `double` always prints with a decimal (`181.0`).
- `\n` works in Java too. `println` adds a newline and `print` doesn't. In `printf`, use `%n`.
- Running `javac` without `-d` puts the `.class` next to the source. Delete it, or use `java File.java` / `javac -d out`. IntelliJ shows `.class` files "decompiled" back into readable code.
- The ▶ button only appears once `src` is marked as a Sources Root (blue folder). In `.idea/*.iml`, `$MODULE_DIR$` means the project folder.

## Q03 – Simple Calculator

**What I asked**
- Can you check my Q03?
- Is my bonus (getting `3.4` instead of `3`) right?

**What I learnt**
- `int / int` gives an `int`. Java drops the decimal (it doesn't round), so `17 / 5` is `3`.
- `%` gives the remainder: `17 % 5` is `2`.
- `double quotient = a / b;` still gives `3.0`. The right side is calculated first as ints, and only then stored in the `double`.
- A cast like `(double) a` converts a value for one calculation. `(double) a / b` gives `3.4`, because a double divided by an int is a double.
- Bracket placement matters: `(double) (a / b)` divides as ints first, so it's still `3.0`.

## Q04 – Temperature Converter

**What I asked**
- Python has `input()`. How do I do that in Java, and do I need it for Q04?
- Can you check my Q04?
- Why do `java src/answers/TemperatureConverter.class` and `java src/answers/TemperatureConverter` fail after `javac`?

**What I learnt**
- Q04 doesn't need input. Hardcode the value in a variable and change it to test.
- Java's `input()` is `Scanner` (`import java.util.Scanner;`). You pick the type when you read (`nextLine()`, `nextInt()`, `nextDouble()`), and you print the prompt yourself with `print`.
- Int division can hide inside formulas. `C * 9 / 5` with ints works for 0, 100 and -40 but gives `98` instead of `98.6` for 37. Using `double` variables fixes it without a cast.
- Variables are lowerCamelCase (`celsius`, `c`). Uppercase names are for constants.
- `°` (degree, ⌥⇧8) is not the same as `º` (ordinal, ⌥0).
- `javac` takes a file path, but classic `java` takes a class name: `java -cp src answers.Q04TemperatureConverter`. `-cp` says where classes start, and the name includes the package, with no `.class`.
- `(wrong name: ...)` means the class's package doesn't match the name I asked for.
- `.class` files don't update when I edit the `.java` file. I have to re-run `javac`, or use one-step `java File.java`.

## Q05 – Swap Two Variables

**What I asked**
- What's up with my Q05? (It ran but printed nothing.)
- Python swaps with tuples (`x, y = y, x`). Does Java have anything like that?
- Why does IntelliJ say "`y` should probably not be assigned to `x`"?
- How do I swap without introducing new variables?

**What I learnt**
- To swap with a third variable, save one value first: `temp = x; x = y; y = temp;`. Without `temp`, `x = y` would overwrite `x` and lose it.
- Print the result, or you can't tell the program worked.
- Java has no tuples or unpacking, so there's no `x, y = y, x`. `temp` is the normal way to swap.
- A `swap(x, y)` method can't swap `int`s, because Java passes copies of values into methods.
- Swap without a temp using a sum: `x = x + y; y = x - y; x = x - y;`. `x` briefly holds both numbers. Writing out a table of the values after each line makes it click.
- In real code, prefer the `temp` version because it's clearer. The `+`/`-` trick is a puzzle.
- IntelliJ's "Suspicious name combination" is a warning (yellow), not an error (red). It flags `x = y` because x/y usually mean coordinates. Here it's on purpose, so ignore it, or suppress it with ⌥↩.

## Q06 – Greeting

**What I asked**
- I don't know anything about `Scanner`. How does it work?
- Can you check my Q06?

**What I learnt**
- `Scanner` reads what the user types, like Python's `input()`. It needs `import java.util.Scanner;` under the `package` line.
- `Scanner scanner = new Scanner(System.in);` creates one that reads from the keyboard. `System.in` is the input version of `System.out`. Create it once and reuse it.
- Java doesn't print the prompt for you. Use `print` (not `println`) first, so the user types on the same line.
- The method you call picks the type: `nextLine()` gives a whole line as a `String`, `next()` one word, `nextInt()` an `int`, and `nextDouble()` a `double`.
- Typing the wrong type (e.g. `hello` into `nextInt()`) crashes with `InputMismatchException`.
- `nextInt()` leaves the Enter behind, so a `nextLine()` right after it returns `""`. Add an extra `scanner.nextLine();` to use up the Enter.
- In IntelliJ, you type input into the Run panel at the bottom.
- A warning that the Scanner is never closed can be ignored for small programs.

## Q07 – Area of a Rectangle

**What I asked**
- Can you check my Q07?
- Why does casting `(double) scanner.nextInt()` still crash on `2.5`?
- Does `nextDouble()` read ints as well?

**What I learnt**
- Read the question fully: it asked for area *and* perimeter. The perimeter is `2 * height + 2 * width`.
- `nextInt()` crashes with `InputMismatchException` on decimals like `2.5`.
- Casting the result, as in `(double) scanner.nextInt()`, doesn't help. `nextInt()` runs first and crashes before the cast happens. The method decides how input is read. A cast only converts the value afterwards.
- `nextDouble()` reads decimals, and whole numbers too (`4` becomes `4.0`). That's widening: an `int` always fits in a `double`, but not the other way around.
- Once `nextDouble()` returns a `double`, `(double)` in front of it is a redundant cast.
- Use `nextDouble()` when decimals make sense (lengths, prices) and `nextInt()` for whole numbers (ages, counts, menu choices).

## Q08 – Age in Days

**What I asked**
- Can you check my Q08?

**What I learnt**
- Age is a whole number, so `nextInt()` and `int` are the right choice. Typing `18.5` crashes it, which is fine for an age in years.
- `365 * age` is a rough answer because it ignores leap years. `365.25` would be closer, but then the result has to be a `double`.

## Q09 – Even or Odd

**What I asked**
- Can you check my Q09? (I'd hardcoded `7` instead of reading input.)

**What I learnt**
- `if (condition) { ... } else { ... }`: the condition goes in brackets, and each branch goes in curly braces.
- `number % 2 == 0` means even. `%` gives the remainder after dividing by 2.
- Check `== 0`, not `== 1`. In Java, `-3 % 2` is `-1`, so `== 1` would call negative odd numbers even.
- Read the question: "Read an integer" means `Scanner`, not a hardcoded value. Test with several inputs, including `0` and negatives.

## Q10 – Biggest of Three

**What I asked**
- Can you check my Q10? (It said `1` was the largest of `5 5 1`.)
- Is it right after the fix and tidying the brackets?

**What I learnt**
- `else if` adds more branches: Java checks each condition in order and runs the first one that's true. `else` runs only if none match.
- `&&` means "and": both sides must be true.
- `>` is "strictly greater", so with a tie (`5 5 1`) neither 5 is greater than the other, and everything falls through to `else`. `>=` fixes it.
- Test ties and negatives, not just three different numbers.
- Comparisons (`>=`) happen before `&&`, so `a >= b && a >= c` needs no extra brackets. Keep the bracket style consistent.
- ⌥⌘L in IntelliJ reformats code (indentation, blank lines).

## Q11 – Grade Calculator

**What I asked**
- Can you check my Q11? (No out-of-range check, and it printed `Fail` instead of `F`.)
- Can you check it again after adding the range check?

**What I learnt**
- Order the `else if` checks from highest to lowest (`>= 90`, then `>= 80`...) so each one only needs a single comparison.
- `||` means "or": the condition is true if either side is true. `grade < 0 || grade > 100` catches anything outside 0–100.
- Put the invalid check first. Otherwise `grade >= 90` catches 150 before the check runs.
- Match the question's output exactly (`Invalid score`, `F`).
- Test the boundaries: `100`, `0`, `60`, `59`, `101`, `-1`.

## Q12 – Leap Year

**What I asked**
- I'm a bit stuck on Q12. (Ended up overthinking it.)
- Can you check my Q12? (It printed `no` for every year.)
- Is it right now?

**What I learnt**
- Turn each part of the rule into a check first (`year % 4 == 0`, `year % 100 != 0`, `year % 400 == 0`), then join them with `&&`/`||` the way the sentence reads. `!=` means "not equal".
- Joining all three with `&&` can never be true: anything divisible by 400 is also divisible by 100. The rule has an "or" in it.
- Java does `&&` before `||` (like `*` before `+`), so `a && b || c` means `(a && b) || c`. Brackets are still worth adding so the grouping is obvious.
- With `||`, Java skips the right side if the left is already true; with `&&`, it skips it if the left is already false.
- Test with the given years (2000, 1900, 2024, 2023). They cover each branch of the rule.

## Q13 – Day of the Week

**What I asked**
- Walk me through `switch` syntax, I forgot.
- Can you check my Q13? (Only `case 1` had a `break`, so 2 printed Tuesday through Sunday plus Unknown.)
- Is it right now?
- What would it look like with the arrow syntax?

**What I learnt**
- `switch (value) { case 1: ... break; default: ... }`: each `case` ends with a colon, and `default` runs when nothing matches, like the final `else`.
- Forgetting `break` means fall-through: Java keeps running every case below the match until it hits a `break` or the closing `}`.
- Arrow form (Java 14+): `case 1 -> ...;` runs only that line, so there's no `break` and no fall-through.
- An arrow switch can give back a value: `String day = switch (number) { case 1 -> "Monday"; ... default -> "Unknown"; };`. `default` is required there, and there's a `;` after the `}`.
- Test every case plus something outside the range (0, 8) to check each prints exactly one line.

## Q14 – Count to 10

**What I asked**
- Help me with the `for` loop syntax.
- Help me with the `while` loop structure.
- Does this look good?

**What I learnt**
- `for (start; condition; step)`: parts split by `;`. Use `<=` to include the last number.
- `while (condition)`: set the counter before the loop, `i++` inside it. Forget `i++` and it never stops.
- A `for` loop's `i` only exists inside it, so `i` can be declared again after.

## Q15 – Multiplication Table

**What I asked**
- Can you check my Q15?

**What I learnt**
- Looping `i = 0; i < 12` with `i + 1` gives the same as `i = 1; i <= 12` with `i`. Either works, it's a style choice.
- Build a full line with `+`: `n + " x " + i + " = " + (n * i)`.

## Q16 – Sum of 1 to N

**What I asked**
- Can you check it?

**What I learnt**
- Running total: `int sum = 0;` before the loop, `sum += i;` inside it.

## Q17 – FizzBuzz

**What I asked**
- How do I do `pass` in Java?
- Is this the most optimal way to structure the if statement?

**What I learnt**
- Java has no `pass`: an empty `{ }` works, or just leave off the `else`.
- Check the most specific case ("both") first, since an `if`/`else if` chain stops at the first match.

## Q18 – Factorial

**What I asked**
- What's up with my Q18? (It printed 0 for everything.)
- Is this better now? (Switched to `long`.)

**What I learnt**
- Running product: start the total at `1` and the loop at `i = 1`. Any `* 0` turns the total into 0 for good.
- `int` overflows past ~2.1 billion and wraps around (13! is wrong). `long` is right up to 20!, then 21! overflows too.

## Q19 – Guess the Number

**What I asked**
- Can you check my Q19? (Random number had no range, guesses weren't counted, then a missing `;`.)
- Is there a better way I could have done this?

**What I learnt**
- `new Random().nextInt(100) + 1` gives 1–100. `nextInt()` with no bound gives any `int`.
- `while (true)` + `break` loops until you stop it. A `do-while` runs at least once and checks the condition at the end.
- If every branch does the same thing (`guesses += 1`), do it once before the `if`.

## Q20 – Triangle Pattern

**What I asked**
- Not sure how to fix my Q20. (`"*" * i` doesn't compile.)

**What I learnt**
- Java can't multiply a `String`. Use `"*".repeat(i)`, or an inner loop with `print` and a `println()` at the end of each row.
- Start `i` at 1 with `<= n` so the first row has 1 star, not 0.

## Q21 – Reverse a String

**What I asked**
- Can you look through my Q21? (Loop went front to back, so it just copied the word.)
- How do I close a `Scanner`? Didn't know I needed to.
- Is this good now?

**What I learnt**
- To reverse, loop backwards from `word.length() - 1` down to `i >= 0`.
- `StringBuilder.append()` builds a string in a loop without making a new `String` every pass.
- `scanner.close()` after the last read. Closing it also closes `System.in`, so do it only once.

## Q22 – Palindrome Check

**What I asked**
- Why can't I do `word == result`? (`String` vs `StringBuilder`.)
- What's wrong now? (Called `result.toString();` on its own line, always printed No.)
- Should be good now? (`Racecar` still said No.)

**What I learnt**
- `==` checks if two objects are the same object. Use `.equals()` to compare a `String`'s contents.
- `toString()` returns a new `String`. Store it or use it directly, or it's thrown away.
- `equalsIgnoreCase()` compares while ignoring upper/lower case. Java variables use camelCase.

## Q23 – Count Vowels

**What I asked**
- Help me fix my Q23, I don't know the syntax. (`[ ]` array, missing `;`, `is in`.)
- Is there a better way I could have written this?

**What I learnt**
- Java array literals use `{ }`, and there's no `in` operator. `"aeiou".indexOf(c) != -1` checks if `c` is in a string.
- `char` (`'a'`) and `String` (`"a"`) are different types and never match each other.
- A for-each loop, `for (char c : sentence.toCharArray())`, goes through each character without an index.

## Q24 – Word Count

**What I asked**
- I'm unsure about my syntax in Q24. (`for` loop missing `i++`, `.length()` on an array.)
- Check now? (Works, but extra spaces give wrong counts.)

**What I learnt**
- A `for` loop needs all three parts: start; condition; step.
- Strings use `.length()`, arrays use `.length` with no brackets.
- `split(" ")` gives an array of words, so `.length` is the word count, no loop needed.

## Q25 – String Comparison

**What I asked**
- I'm not sure what to do for Q25.
- Can you write over what I wrote? (Two literals made `==` print true, so no difference showed.)

**What I learnt**
- Java reuses identical string literals, so `"Hello" == "Hello"` is true by luck. `new String("Hello")` makes a separate object, and `==` is false.
- `==` checks for the same object, `.equals()` checks for the same text. Always use `.equals()` for strings.
- Wrap comparisons in brackets when joining with `+`: `"label " + (a == b)`.

## Q26 – Array Stats

**What I asked**
- How do I get the first item in `nums`, like `nums[0]`? (Had `nums[i]` before the loop, where `i` didn't exist yet.)
- Should be done? (Used `i` instead of `nums[i]`, so got sum 15.)
- Is `for (int n : nums)` the same as Python's `for n in nums`?

**What I learnt**
- `i` is the position, `nums[i]` is the value. Start `min` and `max` at `nums[0]`, not 0.
- A loop variable like `i` only exists inside its loop.
- `for (int n : nums)` is Java's `for n in nums`. Use it when you don't need the index.

## Q27 – Reverse an Array

**What I asked**
- Why is my Q27 incorrect? (Used `.append()` on an array, started the loop at `array.length`, printed the array directly.)
- How do I do this in Java? In Python I'd loop backwards and append to a new list.

**What I learnt**
- Java arrays have a fixed size and no `.append()`. You can only set slots by index: `arr[i] = x`.
- Reverse in place by swapping `array[i]` with `array[length - 1 - i]`, stopping halfway.
- Print arrays with `Arrays.toString(array)`, not `println(array)`.

## Q28 – Find an Element

**What I asked**
- My `break` didn't exit the `while` loop, so `-1` printed even when the element was found. (The `-1` line ran after the `for` with no check, and the `while` looped forever when not found.)

**What I learnt**
- `break` exits only the innermost loop. An `if` is not a loop.
- A `for` loop already visits every element, so the extra `while` wasn't needed.
- Set a `found` flag inside the loop and check it after the loop to print `-1`.

## Q29 – Count Occurrences

**What I asked**
- Check my Q29. (Correct first try.)
- What's the for-each loop, and is it the same as an enhanced for?

**What I learnt**
- No `break` when counting: every element has to be checked.
- For-each and enhanced for are the same loop: `for (int n : array)` gives each value, no index.
- For-each can't give the index or change the array (`n` is a copy), so use a normal `for` for those.

## Q30 – Second Largest

**What I asked**
- Does Java have global variables, so I can use a variable from inside a loop outside it?
- Is my Q30 good? (Starting `secondLargest` at `array[0]` broke when the largest came first.)
- Should I loop to find the smallest value first?

**What I learnt**
- A variable only exists inside the `{ }` it's declared in. Declare it before the loop to use it after.
- Start `secondLargest` at `Integer.MIN_VALUE`, not `array[0]`, so any number can beat it.
- Test with the array in a different order to catch bugs that depend on the order.

## Q31 – isPrime

**What I asked**
- How do I approach Q31?
- Check my Q31. (`n <= 2` returned true, so 0 and 1 printed as prime; loop ran 0–49 instead of 1–50.)

**What I learnt**
- A method has a return type, name and inputs, e.g. `static boolean isPrime(int n)`. `return` ends it straight away.
- Primes are greater than 1 with exactly two divisors, so 0 and 1 are not prime.
- Return `false` as soon as a divisor is found, and `true` after the loop if none was.
