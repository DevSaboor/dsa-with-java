# 📝 Java Control Flow — Assignment

## 📌 Instructions

- Solve each question in Java.
- Use meaningful variable names and proper indentation.
- Trace your code before running it.
- Test normal inputs and relevant edge cases.
- Solutions are provided in expandable sections for self-checking.

---

## Q1. 💰 Salary Increment

Write a program that assigns an increment according to the employee's current salary:

- Salary greater than `20000`: increment of `3000`
- Otherwise, salary greater than `10000`: increment of `2000`
- Otherwise: increment of `1000`

Display the increment and the resulting salary.

Test with salaries `25000`, `15000`, `10000`, and `5000`.

<details>
<summary>Solution</summary>

```java
int salary = 25000;
int increment;

if (salary > 20000) {
    increment = 3000;
} else if (salary > 10000) {
    increment = 2000;
} else {
    increment = 1000;
}

System.out.println("Increment: " + increment);
System.out.println("New salary: " + (salary + increment));
```

The higher threshold is checked first. A salary of exactly `20000` receives `2000`; exactly `10000` receives `1000`, following the specified strict `>` comparisons.

</details>

## Q2. 🔝 Largest of Three Numbers

Write a program that reads three integers and prints the largest. If two or more values are equal and largest, the program must still produce the correct value.

Test with:

- `12, 27, 19`
- `9, 9, 4`
- `5, 5, 5`
- `-3, -8, -1`

<details>
<summary>Solution</summary>

```java
int a = 12;
int b = 27;
int c = 19;

if (a >= b && a >= c) {
    System.out.println(a);
} else if (b >= a && b >= c) {
    System.out.println(b);
} else {
    System.out.println(c);
}
```

</details>

## Q3. 🔤 Character Classification

Write a program that checks whether a character is:

1. A lowercase English letter
2. An uppercase English letter
3. Not an English letter in either of those ranges

Test with `'a'`, `'z'`, `'A'`, `'Z'`, `'7'`, and `'#'`.

<details>
<summary>Solution</summary>

```java
char ch = 'a';

if (ch >= 'a' && ch <= 'z') {
    System.out.println("Lowercase English letter");
} else if (ch >= 'A' && ch <= 'Z') {
    System.out.println("Uppercase English letter");
} else {
    System.out.println("Not an English letter in these ranges");
}
```

Do not use a simple `else` to label every remaining character as uppercase. Digits and punctuation also reach that branch.

</details>

## Q4. 🔍 Loop Tracing

Without running the program, write its exact output and explain how many times the inner loop executes in total.

```java
for (int i = 1; i <= 3; i++) {
    for (int j = 1; j <= 2; j++) {
        System.out.println(i + " " + j);
    }
}
```

<details>
<summary>Solution</summary>

```text
1 1
1 2
2 1
2 2
3 1
3 2
```

The outer loop executes three times. The inner loop executes twice for every outer iteration, giving `3 × 2 = 6` inner-loop executions.

</details>

## Q5. 🌀 Fibonacci Number

Write an iterative Java program that prints the \(n\)-th Fibonacci number using:

\[
F(0)=0,\quad F(1)=1
\]

Test with `n = 0`, `n = 1`, and `n = 7`. Decide how your program should handle negative input.

<details>
<summary>Solution</summary>

```java
int n = 7;

if (n < 0) {
    System.out.println("Input must be non-negative");
} else if (n == 0) {
    System.out.println(0);
} else {
    int a = 0;
    int b = 1;

    for (int i = 2; i <= n; i++) {
        int next = a + b;
        a = b;
        b = next;
    }

    System.out.println(b);
}
```

Expected results:

- `n = 0` → `0`
- `n = 1` → `1`
- `n = 7` → `13`

The example uses `int`; large Fibonacci values can overflow. A production-ready version should choose an appropriate numeric type or handle overflow.

</details>

## Q6. 🔢 Count a Digit

Write a program that counts how many times a target digit occurs in a non-negative integer.

Example: number `12231`, target digit `2` → `2` occurrences.

Your program must also handle the number `0` correctly.

<details>
<summary>Solution</summary>

```java
int number = 12231;
int target = 2;
int count = 0;

if (number == 0) {
    count = (target == 0) ? 1 : 0;
} else {
    while (number > 0) {
        int digit = number % 10;

        if (digit == target) {
            count++;
        }

        number /= 10;
    }
}

System.out.println(count);
```

For a general solution, validate that `number >= 0` and `target` is between `0` and `9`.

</details>

## Q7. 🔄 Reverse an Integer

Write a program that reverses the digits of a positive integer.

Example: `1234` → `4321`.

Then explain what happens to leading zeros in the reversed result. Consider what could happen if the reversed number exceeds the `int` range.

<details>
<summary>Solution</summary>

```java
int number = 1234;
int reversed = 0;

while (number > 0) {
    int digit = number % 10;
    reversed = reversed * 10 + digit;
    number /= 10;
}

System.out.println(reversed);
```

If the input is `1200`, the numeric result is `21`, not `0021`; integer values do not preserve leading zeros. Very large reversed values may overflow `int`.

</details>

## Q8. 📅 Weekday or Weekend

Write a program that receives a day number from `1` to `7` and prints whether it is a weekday or weekend.

Use `switch` and handle invalid values.

<details>
<summary>Solution</summary>

```java
int day = 6;

switch (day) {
    case 1, 2, 3, 4, 5 -> System.out.println("Weekday");
    case 6, 7 -> System.out.println("Weekend");
    default -> System.out.println("Invalid day");
}
```

This uses arrow-style switch labels supported by modern Java. If your course requires traditional `case` labels, use `break` after each branch instead.

</details>

## Q9. 🪆 Nested Switch

Write a program that selects a department and then a role within that department.

- Department `1`: Engineering
- Department `2`: Human Resources
- Role `1`: Manager
- Role `2`: Developer

Use a nested `switch`. Handle unknown departments and roles.

<details>
<summary>Solution</summary>

```java
int department = 1;
int role = 2;

switch (department) {
    case 1:
        System.out.println("Engineering");

        switch (role) {
            case 1 -> System.out.println("Manager");
            case 2 -> System.out.println("Developer");
            default -> System.out.println("Unknown role");
        }
        break;

    case 2:
        System.out.println("Human Resources");

        switch (role) {
            case 1 -> System.out.println("Manager");
            case 2 -> System.out.println("Developer");
            default -> System.out.println("Unknown role");
        }
        break;

    default:
        System.out.println("Unknown department");
}
```

The outer `break` exits the outer traditional switch. The inner switch selects a role independently.

</details>

## Q10. 🐛 Debug the Calculator Logic

Consider this code:

```java
int a = 10;
int b = 0;
int ans = 0;
char operator = '/';

if (operator == '+') {
    ans = a + b;
}
if (operator == '-') {
    ans = a - b;
}
if (operator == '*') {
    ans = a * b;
}
if (operator == '/') {
    System.out.println(a / b);
}

System.out.println("Answer: " + ans);
```

Identify at least two problems and rewrite the logic so that it:

- Performs only the matching operation.
- Handles division by zero.
- Does not print a misleading result when an operation is invalid.

<details>
<summary>Solution</summary>

Problems:

1. Division by zero throws `ArithmeticException` for integer division.
2. The final `ans` may print a default or stale value even when the operation fails.
3. Independent `if` statements are less appropriate here than an `if-else-if` chain or `switch`.

One corrected version:

```java
int a = 10;
int b = 0;
char operator = '/';

switch (operator) {
    case '+':
        System.out.println(a + b);
        break;
    case '-':
        System.out.println(a - b);
        break;
    case '*':
        System.out.println(a * b);
        break;
    case '/':
        if (b == 0) {
            System.out.println("Cannot divide by zero");
        } else {
            System.out.println(a / b);
        }
        break;
    default:
        System.out.println("Invalid operator");
}
```

Because these are integers, division truncates the fractional part. For example, `7 / 2` evaluates to `3`.

</details>

## 💭 Reflection

After completing the assignment, make sure you can explain:

- Why condition order matters.
- Why `do-while` executes at least once.
- How `break` differs from `continue`.
- Why String content comparison uses `.equals()`.
- How to test boundary values and invalid input.