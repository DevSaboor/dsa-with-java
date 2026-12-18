# 🛠️ Mini Project — Console Calculator

## 🎯 Overview

Build a menu-driven calculator that performs basic arithmetic operations. This project combines conditional logic, loops, `switch`, user input, and input validation.

## ✨ Features

- Addition, subtraction, multiplication, and integer division
- Remainder operation
- Repeated calculations until the user chooses to exit
- Division and remainder-by-zero checks
- Invalid operator/menu-choice handling
- Clear output for each calculation

## 🧠 Concepts Practiced

| Concept | Application |
|---|---|
| `do-while` | Display the menu at least once and repeat it |
| `switch` | Select the requested operation |
| `if-else` | Validate divisors before division or remainder |
| `break` | Exit a switch branch |
| Boolean conditions | Control the menu loop |
| `Scanner` | Read menu choices and operands |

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

## 📝 Implementation Notes

- This calculator uses `double` for operands, so division can produce fractional results.
- The remainder operator `%` is supported for numeric operands.
- The program rejects non-numeric input rather than crashing.
- Division and remainder by zero are rejected.
- The calculator does not implement advanced operations, expression parsing, or operator precedence.

## 🚀 Possible Extensions

Try these only after the core version works:

1. Add exponentiation.
2. Add a calculation history.
3. Separate input, calculation, and menu logic into methods.
4. Add a “continue with previous result” feature.
5. Add tests for invalid choices, zero divisors, decimals, and negative numbers.