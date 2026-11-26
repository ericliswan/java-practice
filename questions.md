# Java Practice Questions

Put each answer in `src/answers/` as its own file named `QNN<Title>.java`, e.g. `src/answers/Q01HelloWorld.java`.
Run a single file with: `java src/answers/Q01HelloWorld.java`

---

## Level 1: Basics (variables, printing, math)

**Q01. Hello World**
Print `Hello, World!` to the console.

**Q02. About Me**
Store your name (String), age (int), and height in meters (double) in variables. Print a sentence using all three.

**Q03. Simple Calculator**
Given two ints `a = 17` and `b = 5`, print their sum, difference, product, quotient, and remainder.
*Bonus:* Why does `17 / 5` give `3`? Make it print `3.4` instead.

**Q04. Temperature Converter**
Convert a Celsius value to Fahrenheit using `F = C * 9 / 5 + 32`. Try `C = 0`, `100`, and `-40`.

**Q05. Swap Two Variables**
Given `int x = 3, y = 8;`, swap their values and print them. Then do it again *without* a third variable.

---

## Level 2: User Input (Scanner)

**Q06. Greeting**
Ask the user for their name with `Scanner` and print `Hello, <name>!`.

**Q07. Area of a Rectangle**
Read width and height from the user and print the area and perimeter.

**Q08. Age in Days**
Ask the user's age in years and print roughly how many days old they are.

---

## Level 3: Conditionals (if / else / switch)

**Q09. Even or Odd**
Read an integer and print whether it's even or odd.

**Q10. Biggest of Three**
Read three numbers and print the largest one. Don't use `Math.max`.

**Q11. Grade Calculator**
Read a score 0–100 and print the letter grade: A (90+), B (80+), C (70+), D (60+), F (below 60).
Print `Invalid score` if it's outside 0–100.

**Q12. Leap Year**
A year is a leap year if it's divisible by 4, except years divisible by 100, unless also divisible by 400.
Read a year and print whether it's a leap year. Test: 2000 (yes), 1900 (no), 2024 (yes), 2023 (no).

**Q13. Day of the Week**
Read a number 1–7 and use a `switch` to print the day name (1 = Monday).

---

## Level 4: Loops (for / while)

**Q14. Count to 10**
Print numbers 1 to 10 with a `for` loop, then again with a `while` loop.

**Q15. Multiplication Table**
Read a number `n` and print its times table from `n x 1` to `n x 12`.

**Q16. Sum of 1 to N**
Read `n` and print the sum `1 + 2 + ... + n`.

**Q17. FizzBuzz**
Print 1 to 100. For multiples of 3 print `Fizz`, multiples of 5 print `Buzz`, multiples of both print `FizzBuzz`.

**Q18. Factorial**
Read `n` and print `n!` (e.g. `5! = 120`). What happens at `n = 21` with `int`? Try `long`.

**Q19. Guess the Number**
Pick a random number 1–100 (`new java.util.Random().nextInt(100) + 1`). Let the user guess until correct, printing `Too high` / `Too low`. Print how many guesses it took.

**Q20. Triangle Pattern**
Read `n` and print a triangle of stars. For `n = 4`:
```
*
**
***
****
```

---

## Level 5: Strings

**Q21. Reverse a String**
Read a word and print it reversed. Do it with a loop (no `StringBuilder.reverse()`).

**Q22. Palindrome Check**
Read a word and print whether it's a palindrome (`racecar` yes, `hello` no). Ignore case.

**Q23. Count Vowels**
Read a sentence and count the vowels in it.

**Q24. Word Count**
Read a sentence and print how many words it has. *Hint:* `split(" ")`.

**Q25. String Comparison**
Write a small program showing the difference between `==` and `.equals()` for Strings. Explain in a comment why it matters.

---

## Level 6: Arrays

**Q26. Array Stats**
Given `int[] nums = {4, 8, 15, 16, 23, 42};`, print the sum, average, min, and max.

**Q27. Reverse an Array**
Reverse an array in place (no new array) and print it.

**Q28. Find an Element**
Search an array for a target value and print its index, or `-1` if it's not there.

**Q29. Count Occurrences**
Given an array of ints, count how many times a given number appears.

**Q30. Second Largest**
Find the second largest number in an array without sorting it.

---

## Level 7: Methods

**Q31. isPrime**
Write `static boolean isPrime(int n)`. Use it to print all primes from 1 to 50.

**Q32. Max of Array**
Write `static int max(int[] arr)` that returns the largest value.

**Q33. Overloading**
Write three methods all named `add`: one for two ints, one for three ints, one for two doubles.

**Q34. Recursion: Fibonacci**
Write `static int fib(int n)` recursively. Print the first 15 Fibonacci numbers.

---

## Level 8: Classes & Objects (intro to OOP)

**Q35. Dog Class**
Create a `Dog` class with `name` and `age` fields, a constructor, and a `bark()` method. Make two dogs and have them bark.

**Q36. Bank Account**
Create a `BankAccount` class with a private `balance`, plus `deposit(double)`, `withdraw(double)`, and `getBalance()`.
Don't allow negative deposits or withdrawing more than the balance.

**Q37. Rectangle Class**
Create a `Rectangle` class with `width` and `height`, and methods `area()` and `perimeter()`. Override `toString()` to print it nicely.

**Q38. Student Grades**
Create a `Student` class holding a name and an `ArrayList<Integer>` of grades. Add methods `addGrade(int)` and `average()`.
Create a few students and print who has the highest average.

---

## Mini Projects (put it all together)

**P1. To-Do List (console)**
Menu loop: 1) add task 2) list tasks 3) remove task 4) quit. Store tasks in an `ArrayList<String>`.

**P2. Rock, Paper, Scissors**
Play against the computer. Keep score and let the user play again until they type `quit`.

**P3. Simple ATM**
Use your `BankAccount` from Q36 behind a menu: check balance, deposit, withdraw, exit.
