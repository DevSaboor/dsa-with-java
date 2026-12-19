# 🛠️ Mini Project — Number Toolkit

## 🎯 Goal

Build a console-based Java program that uses reusable methods to perform number-related operations. Instead of placing every algorithm directly inside `main()`, separate each operation into a method.

It uses concepts from chapters 1 to 7. The input-validation pattern comes from the chapter 6 calculator, and one plain `int[]` array is used to hold the user's numbers (arrays are covered fully in chapter 8).

## ✨ Features

- Check whether an integer is prime.
- Check whether an integer is a three-digit Armstrong number.
- Print all three-digit Armstrong numbers.
- Calculate the sum of any number of integer arguments using varargs.
- Demonstrate method overloading.
- Handle invalid menu choices.

## 🧠 Concepts Practiced

| Concept | Application | Chapter |
|---|---|---|
| Methods and return types | Each operation has a dedicated method | 7 |
| Parameters and arguments | Pass numbers into operations | 7 |
| `boolean` return values | Prime and Armstrong checks | 7 |
| Varargs | Add a variable number of integers | 7 |
| Overloading | Sum two integers or accept varargs | 7 |
| Scope | Keep temporary variables local to their methods | 7 |
| `switch`, `do-while`, `for` | Menu selection and repetition | 6 |
| `hasNextInt()` validation | Reject bad input without crashing | 6 (calculator project) |
| Basic `int[]` array | Hold the typed numbers so they can be passed to the varargs method | 7 (varargs), full coverage in 8 |

## ▶️ How to Run

Compile and run from this directory:

```bash
javac NumberToolkit.java
java NumberToolkit
```

## 🧪 Example Session

```text
=== Number Toolkit ===
1. Check prime
2. Check three-digit Armstrong number
3. List three-digit Armstrong numbers
4. Sum integers
0. Exit
Choose an option: 1
Enter an integer: 17
17 is prime.

=== Number Toolkit ===
...
Choose an option: 0
Toolkit closed.
```

## 📝 Design Notes

- `main()` handles the menu and user interaction.
- Each calculation is implemented in a separate method.
- `isPrime()` returns a Boolean rather than printing its own result.
- `isArmstrong()` is deliberately limited to three-digit positive integers.
- `sum(int... values)` accepts zero or more integer arguments.
- Invalid numeric input is handled without terminating the program unexpectedly.
- A plain `int[] values` collects the numbers the user types, then `sum(values)` passes the array to the varargs method `sum(int... values)`. Arrays are only touched here because varargs are arrays underneath. Chapter 8 covers them properly.

## 🚀 Possible Extensions

1. Add a digit-counting method.
2. Add a method to reverse a positive integer.
3. Add a menu option to display all primes in a range.
4. Add unit tests for boundary cases.
5. Split the toolkit into separate classes when the program becomes larger.