# 🛠️ Mini-Project — Command-Line Multi-Converter

Build a small interactive Java program that combines the main concepts from this chapter.

The project should feel like an actual small utility rather than another isolated "Hello World" exercise.

---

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

---

# 1. 🌡️ Celsius → Fahrenheit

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

---

# 2. 💵 USD → PKR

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

---

# 3. 🚪 Exit

When the user chooses:

```text
3
```

the program should stop.

Example:

```text
Thank you for using Multi-Converter!
```

---

# 4. 🔁 Invalid Choices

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

---

# 5. 🧠 Concepts You Must Use

Your implementation should demonstrate:

* `Scanner`
* `int`
* `double` or `float`
* variables
* arithmetic operators
* type conversion/casting where appropriate
* `if/else` or `switch` if you have learned it
* `while`
* console output

Do not use external libraries.

---

# 6. 🗺️ Suggested Program Flow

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

---

# 7. 📋 Requirements

### Required

* Menu is displayed.
* User can choose Celsius → Fahrenheit.
* User can choose USD → PKR.
* User can exit.
* Program loops until exit.
* Invalid choices are handled.
* Decimal input works correctly.
* Output is readable.
* Code is divided logically instead of becoming one giant block.

### Optional

If you want an extra challenge:

* Add Fahrenheit → Celsius.
* Add PKR → USD.
* Add a fourth conversion of your choice.
* Format results to two decimal places.
* Improve the menu appearance.

---

# 8. 🧪 Example Session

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

---

# 🧠 Before You Code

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

---

# 🚫 Constraints

For this version:

* No external libraries.
* No GUI.
* No database.
* No APIs.
* No advanced Java collections.
* No unnecessary classes or frameworks.

Keep it simple and make the fundamentals work first.