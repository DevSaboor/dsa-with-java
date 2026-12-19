# 🛠️ Mini Project — Command-Line Multi-Converter

Build a small interactive Java program that combines the main concepts from this chapter.

The project should feel like an actual small utility rather than another isolated "Hello World" exercise.

## 🎯 Goal

Create a command-line converter with three options:

```text
========================
   MULTI-CONVERTER
========================

1. Celsius → Fahrenheit
2. USD → PKR
3. Exit

Enter your choice:
```

The program should continue running until the user chooses `3`.

Everything here comes from chapter 5 (and earlier). No methods, arrays, or later topics are needed.

## ✨ Features

### 1. 🌡️ Celsius → Fahrenheit

Ask the user for a Celsius temperature.

Formula:

```text
F = (C × 9 / 5) + 32
```

Example:

```text
Enter Celsius: 25

Fahrenheit: 77.0
```

Use a floating-point type so decimal temperatures work correctly.

### 2. 💵 USD → PKR

Use a **fixed practice conversion rate**:

```text
1 USD = 280 PKR
```

This is intentionally a classroom value, not a live exchange rate.

Formula:

```text
PKR = USD × 280
```

Example:

```text
Enter USD: 10

PKR: 2800.0
```

### 3. 🚪 Exit

When the user chooses:

```text
3
```

the program should stop.

Example:

```text
Thank you for using Multi-Converter!
```

### 4. 🔁 Invalid Choices

If the user enters something such as:

```text
7
```

display:

```text
Invalid choice.
Please select 1, 2, or 3.
```

Then show the menu again.

### 📋 Requirements

* Menu is displayed.
* User can choose Celsius → Fahrenheit.
* User can choose USD → PKR.
* User can exit.
* Program loops until exit.
* Invalid choices are handled.
* Decimal input works correctly.
* Output is readable.
* Code is divided logically instead of becoming one giant block.

## 🧠 Concepts Practiced

| Concept | Application | Chapter |
|---|---|---|
| `Scanner` | Read the menu choice and the amounts | 5 |
| `int` | Store the menu choice and the fixed rate | 5 |
| `double` | Store decimal temperatures and money amounts | 5 |
| Arithmetic operators | Apply the conversion formulas | 5 |
| Type promotion | `usd * rate` mixes a `double` and an `int` | 5 |
| `if / else if / else` | Choose which conversion to run | 5 |
| `while` | Keep showing the menu until the user exits | 5 |

## ▶️ How to Run

From this directory, compile and run:

```bash
javac Multi_Converter.java
java Multi_Converter
```

## 🧪 Example Session

```text
========================
   MULTI-CONVERTER
========================

1. Celsius → Fahrenheit
2. USD → PKR
3. Exit

Enter your choice: 1

Enter Celsius: 25

Fahrenheit: 77.0


========================
   MULTI-CONVERTER
========================

1. Celsius → Fahrenheit
2. USD → PKR
3. Exit

Enter your choice: 2

Enter USD: 15

PKR: 4200.0


========================
   MULTI-CONVERTER
========================

1. Celsius → Fahrenheit
2. USD → PKR
3. Exit

Enter your choice: 3

Thank you for using Multi-Converter!
```

## 📝 Design Notes

### 🧠 Before You Code

Do not immediately start typing Java.

First write:

1. Variables needed
2. Input required
3. Menu logic
4. Conversion formulas
5. Loop condition
6. Exit condition
7. Invalid-input behavior

Then implement it.

This is where the algorithmic thinking from the earlier chapters starts becoming actual Java programming.

### 🗺️ Suggested Program Flow

```text
START
  ↓
Display Menu
  ↓
Read Choice
  ↓
┌───────────────┐
│ Choice = 1?   │
└───────┬───────┘
        ↓
      Yes → Read Celsius
        ↓
      Convert
        ↓
      Display Result
        ↓
      Menu

Choice = 2?
        ↓
      Yes → Read USD
        ↓
      Convert
        ↓
      Display PKR
        ↓
      Menu

Choice = 3?
        ↓
      Yes → EXIT

Otherwise
        ↓
   Invalid Choice
        ↓
      Menu
```

### 🔍 How the Reference Code Works

- `choice` starts at `0`, so the `while (choice != 3)` loop always runs at least once.
- The menu is printed **inside** the loop, so it reappears after every conversion.
- `celsius * 9 / 5` is evaluated left to right using `double`, so there is no integer-division problem. Writing `9 / 5 * celsius` would be wrong, because `9 / 5` is `1` when both are `int`.
- `rate` is an `int`, but `usd * rate` is calculated as a `double` because Java promotes the `int` automatically.
- **Known limitation:** typing a non-number such as `abc` at a menu prompt crashes the program with an `InputMismatchException`. Fixing this needs input validation, which the chapter 6 calculator introduces with `hasNextInt()`.

### 🚫 Constraints

For this version:

* No external libraries.
* No GUI.
* No database.
* No APIs.
* No advanced Java collections.
* No unnecessary classes or frameworks.

Keep it simple and make the fundamentals work first.

## 🚀 Possible Extensions

If you want an extra challenge:

* Add Fahrenheit → Celsius.
* Add PKR → USD.
* Add a fourth conversion of your choice.
* Format results to two decimal places.
* Improve the menu appearance.
* Stop the program crashing on non-numeric input (revisit this after chapter 6).
