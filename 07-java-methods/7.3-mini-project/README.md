# 🛠️ Mini Project — Number Toolkit

## 🎯 Overview

Build a console-based Java program that uses reusable methods to perform number-related operations. Instead of placing every algorithm directly inside `main()`, separate each operation into a method.

## ✨ Features

- Check whether an integer is prime.
- Check whether an integer is a three-digit Armstrong number.
- Print all three-digit Armstrong numbers.
- Calculate the sum of any number of integer arguments using varargs.
- Demonstrate method overloading.
- Handle invalid menu choices.

## 🧠 Concepts Practiced

| Concept | Application |
|---|---|
| Methods and return types | Each operation has a dedicated method |
| Parameters and arguments | Pass numbers into operations |
| `boolean` return values | Prime and Armstrong checks |
| Varargs | Add a variable number of integers |
| Overloading | Sum two integers or accept varargs |
| `switch` and loops | Menu selection and repetition |
| Scope | Keep temporary variables local to their methods |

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

## 🚀 Possible Extensions

1. Add a digit-counting method.
2. Add a method to reverse a positive integer.
3. Add a menu option to display all primes in a range.
4. Add unit tests for boundary cases.
5. Split the toolkit into separate classes when the program becomes larger.