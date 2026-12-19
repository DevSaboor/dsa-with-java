# 🛠️ Mini Project — Console Calculator

## 🎯 Goal

Build a menu-driven calculator that performs basic arithmetic operations. This project combines conditional logic, loops, `switch`, user input, and input validation.

It uses only concepts from chapters 1 to 6. The one technique that is new here, input validation with `hasNextInt()`, is explained under Design Notes.

## ✨ Features

- Addition, subtraction, multiplication, and integer division
- Remainder operation
- Repeated calculations until the user chooses to exit
- Division and remainder-by-zero checks
- Invalid operator/menu-choice handling
- Clear output for each calculation

## 🧠 Concepts Practiced

| Concept | Application | Chapter |
|---|---|---|
| `do-while` | Display the menu at least once and repeat it | 6 |
| `switch` | Select the requested operation | 6 |
| `if-else` | Validate divisors and the menu range | 5–6 |
| `break` | Exit a switch branch | 6 |
| `continue` | Skip the rest of a round after an exit or invalid choice | 6 |
| Boolean conditions (`\|\|`) | Detect menu choices outside 1–5 | 6 |
| `while` | Ask again until the input is valid | 5–6 |
| `Scanner` | Read menu choices and operands | 5 |
| `hasNextInt()` / `hasNextDouble()` | Check the next input before reading it, so bad input cannot crash the program | ✨ New in this project |

## ▶️ How to Run

From this directory, compile and run:

```bash
javac Calculator.java
java Calculator
```

Ensure a compatible JDK is installed and available in your terminal.

## 🧪 Example Session

```text
=== Console Calculator ===
1. Addition (+)
2. Subtraction (-)
3. Multiplication (*)
4. Division (/)
5. Remainder (%)
0. Exit
Choose an option: 1
Enter first number: 12
Enter second number: 8
Result: 20

=== Console Calculator ===
...
Choose an option: 0
Calculator closed.
```

## 📝 Design Notes

- This calculator uses `double` for operands, so division can produce fractional results.
- The remainder operator `%` is supported for numeric operands.
- The program rejects non-numeric input rather than crashing.
- Division and remainder by zero are rejected.
- The calculator does not implement advanced operations, expression parsing, or operator precedence.
- `continue` inside a `do-while` jumps straight to the `while (choice != 0)` check. After choosing `0`, the condition is false, so the loop ends.

### 🛡️ Input Validation Pattern

```java
while (!input.hasNextInt()) {
    System.out.println("Invalid input. Enter a menu number.");
    input.next();              // throw away the bad token
}
choice = input.nextInt();
```

- `hasNextInt()` only **looks** at the next token. It does not consume it.
- If the token is not an integer, `next()` discards it. Without that line the loop would repeat forever on the same bad token.
- Once the loop exits, `nextInt()` is guaranteed to succeed.

## 🚀 Possible Extensions

Try these only after the core version works:

1. Add exponentiation.
2. Add a calculation history.
3. Separate input, calculation, and menu logic into methods.
4. Add a “continue with previous result” feature.
5. Add tests for invalid choices, zero divisors, decimals, and negative numbers.