# 🧭 Java Control Flow

Control flow determines **which statements execute, in what order, and how many times**. Java provides conditional statements, loops, and `switch` constructs to control program execution.

## 1. 🚦 Conditional Statements

Conditional statements select a path based on a Boolean expression (`true` or `false`).

### `if`

Executes a block only when its condition is `true`.

```java
int salary = 25000;

if (salary > 20000) {
    System.out.println("Higher salary bracket");
}
```

If the condition is `false`, the block is skipped.

### `if-else`

Chooses between two paths.

```java
int number = 7;

if (number % 2 == 0) {
    System.out.println("Even");
} else {
    System.out.println("Odd");
}
```

The `%` operator returns the remainder. A number divisible by `2` has remainder `0`.

### `if-else-if` ladder

Checks multiple conditions in order. **The first condition that evaluates to `true` executes its block; the remaining branches are skipped.**

```java
int salary = 25000;

if (salary > 20000) {
    System.out.println("Increment: 3000");
} else if (salary > 10000) {
    System.out.println("Increment: 2000");
} else {
    System.out.println("Increment: 1000");
}
```

The order matters. If `salary > 10000` appeared first, a salary of `25000` would match that branch and never reach `salary > 20000`.

For threshold-based conditions, check the more specific or higher threshold first.

### Nested `if`

An `if` statement can appear inside another conditional block.

```java
int age = 20;
boolean hasID = true;

if (age >= 18) {
    if (hasID) {
        System.out.println("Requirements satisfied");
    }
}
```

Use nesting when one decision depends on another. If conditions are independent, separate statements may be clearer.

### 🗺️ Visual: How an `if / else if / else` Chain Runs

```mermaid
flowchart TD
    A(["Start"]) --> B{"Condition 1 true?"}
    B -- "Yes" --> C["Run block 1"]
    B -- "No" --> D{"Condition 2 true?"}
    D -- "Yes" --> E["Run block 2"]
    D -- "No" --> F["Run the else block"]
    C --> G(["Continue after the chain"])
    E --> G
    F --> G
```

Only the **first** branch whose condition is true runs. All the others are skipped.


## 2. ✅ Boolean and Logical Operators

| Operator | Meaning | Example |
|---|---|---|
| `&&` | AND: both conditions must be true | `age >= 18 && hasID` |
| &#124; &#124; | OR: at least one condition must be true | day == 6 &#124; &#124; day == 7 |
| `!` | NOT: reverses a Boolean value | `!isValid` |
| `==` | Equal to | `number == 10` |
| `!=` | Not equal to | `number != 0` |
| `>` / `<` | Greater than / less than | `salary > 10000` |
| `>=` / `<=` | Greater/less than or equal to | `marks >= 50` |

Java's `&&` and `||` use **short-circuit evaluation**:

- With `A && B`, if `A` is `false`, Java does not evaluate `B`.
- With `A || B`, if `A` is `true`, Java does not evaluate `B`.

Example:

```java
int number = 10;

if (number != 0 && 100 / number > 5) {
    System.out.println("Condition satisfied");
}
```

The first condition protects the division from a zero divisor. If `number` is `0`, the second expression is skipped.

## 3. 🔤 Character Range Checks

Java's relational operators can compare `char` values.

For basic English letters:

```java
char ch = 'G';

if (ch >= 'a' && ch <= 'z') {
    System.out.println("Lowercase English letter");
} else if (ch >= 'A' && ch <= 'Z') {
    System.out.println("Uppercase English letter");
} else {
    System.out.println("Not an English letter in these ranges");
}
```

Important: use `>=` and `<=` to include the boundary characters. Using `ch > 'a'` would exclude `'a'`.

This range-checking approach covers basic English letters, not every letter from every writing system.

## 4. 🔁 Loops

Loops repeat a block while a condition allows execution. The choice of loop depends on when the condition is checked and whether the number of iterations is known.

### `for` loop

Useful when initialization, a continuation condition, and an update can be expressed together.

```java
for (int i = 1; i <= 5; i++) {
    System.out.println(i);
}
```

Execution order:

1. Initialize `i` to `1` once.
2. Check `i <= 5`.
3. Execute the body if the condition is true.
4. Execute `i++`.
5. Return to the condition check.
6. Stop when the condition becomes false.

Output:

```text
1
2
3
4
5
```

### `while` loop

Checks the condition before every iteration. It is useful when the number of repetitions depends on a condition or input.

```java
int number = 1;

while (number <= 5) {
    System.out.println(number);
    number++;
}
```

If the condition is initially `false`, the body executes zero times.

### `do-while` loop

Checks the condition after executing the body, so the body executes **at least once**.

```java
int choice;

do {
    System.out.println("1. Continue");
    System.out.println("0. Exit");
    choice = 0; // Demonstration only
} while (choice != 0);
```

A `do-while` loop ends with a semicolon after the condition:

```java
} while (condition);
```

This makes it useful for menu-driven programs that must display a menu before checking whether the user wants to continue.

### Comparing the loops

| Loop | Condition checked | Minimum body executions |
|---|---|---:|
| `for` | Before each iteration | 0 |
| `while` | Before each iteration | 0 |
| `do-while` | After each iteration | 1 |

These loops can often solve the same problem. Choose the one that makes the intended logic easiest to understand.

### Common loop mistakes

- **Off-by-one errors:** `i < 5` and `i <= 5` produce different iteration counts.
- **Missing update:** a loop variable may never change, causing an infinite loop.
- **Wrong update direction:** the variable may move away from the stopping condition.
- **Incorrect initial value:** the loop may skip a required case.
- **Unintended extra iteration:** check whether the first and last values should be included.

Always trace the initialization, condition, body, and update when debugging a loop.

### 🗺️ Visual: The Life Cycle of a Loop

```mermaid
flowchart TD
    A(["Start"]) --> B["Initialize the counter"]
    B --> C{"Condition true?"}
    C -- "Yes" --> D["Run the loop body"]
    D --> E["Update the counter"]
    E --> C
    C -- "No" --> F(["Exit the loop"])
```

A `for` loop packs the same three steps into one line: `for (initialize; condition; update)`.


## 5. 🪆 Nested Loops

A nested loop is a loop inside another loop. The inner loop completes its iterations for each iteration of the outer loop.

```java
for (int row = 1; row <= 3; row++) {
    for (int column = 1; column <= 2; column++) {
        System.out.println(row + ", " + column);
    }
}
```

Output:

```text
1, 1
1, 2
2, 1
2, 2
3, 1
3, 2
```

The outer loop runs three times. For each outer iteration, the inner loop runs twice, producing six printed pairs.

Do not assume every nested loop is automatically \(O(n^2)\). Complexity depends on the actual iteration counts of both loops.

### 🗺️ Visual: Order of Execution

```text
for (int i = 1; i <= 3; i++) {          // outer loop: runs 3 times
    for (int j = 1; j <= 2; j++) {      // inner loop: runs 2 times for EACH i
        System.out.println(i + "," + j);
    }
}

i = 1  →  j = 1, j = 2      prints 1,1   1,2
i = 2  →  j = 1, j = 2      prints 2,1   2,2
i = 3  →  j = 1, j = 2      prints 3,1   3,2

Body runs: 3 × 2 = 6 times
```

The inner loop starts over completely every time the outer loop moves forward one step.


## 6. ⏭️ `break` and `continue`

### `break`

Immediately exits the nearest enclosing loop or `switch`.

```java
for (int i = 1; i <= 10; i++) {
    if (i == 4) {
        break;
    }
    System.out.println(i);
}
```

Output:

```text
1
2
3
```

### `continue`

Skips the rest of the current loop iteration and moves to the next iteration.

```java
for (int i = 1; i <= 5; i++) {
    if (i == 3) {
        continue;
    }
    System.out.println(i);
}
```

Output:

```text
1
2
4
5
```

With nested loops, `break` and `continue` affect the nearest enclosing loop, not every loop at once.

### 🗺️ Visual: Where `break` and `continue` Jump To

```mermaid
flowchart TD
    A{"Loop condition true?"} -- "No" --> Z(["Loop ends"])
    A -- "Yes" --> B["Start of loop body"]
    B --> C{"break reached?"}
    C -- "Yes" --> Z
    C -- "No" --> D{"continue reached?"}
    D -- "Yes" --> U["Next iteration"]
    D -- "No" --> E["Rest of the body"]
    E --> U
    U --> A
```

- `break` leaves the loop completely.
- `continue` skips the rest of the current round and goes to the next iteration.


## 7. 🎛️ `switch` Statements

A `switch` selects a branch by matching one expression against possible case values. It can be clearer than a long `if-else-if` ladder when comparing one value against several discrete options.

### Traditional `switch`

```java
int day = 2;

switch (day) {
    case 1:
        System.out.println("Monday");
        break;
    case 2:
        System.out.println("Tuesday");
        break;
    case 3:
        System.out.println("Wednesday");
        break;
    default:
        System.out.println("Other day");
}
```

`day` matches `case 2`, so the program prints `Tuesday` and exits the switch at `break`.

- `case` specifies a possible matching value.
- `break` exits the switch.
- `default` runs if no case matches; it is optional.
- Duplicate case values are not allowed.
- Case matching is exact; it does not perform a range check.

Without `break`, execution can continue into the following case body. This is called **fall-through**.

Fall-through example:

```java
int value = 1;

switch (value) {
    case 1:
        System.out.println("One");
    case 2:
        System.out.println("Two");
        break;
    default:
        System.out.println("Other");
}
```

Output:

```text
One
Two
```

Because there is no `break` after `case 1`, execution continues into `case 2`.

Traditional `switch` supports compatible integral types such as `byte`, `short`, `char`, and `int`, as well as `String` and enum values. It does not accept `long`, `float`, `double`, or `boolean` as the selector type.

### Arrow-style `switch`

Modern Java supports arrow labels, which do not fall through into the next case.

```java
int day = 2;

switch (day) {
    case 1 -> System.out.println("Monday");
    case 2 -> System.out.println("Tuesday");
    case 3 -> System.out.println("Wednesday");
    default -> System.out.println("Other day");
}
```

Arrow-style labels do not need `break`.

Multiple labels can share one outcome:

```java
int day = 6;

switch (day) {
    case 1, 2, 3, 4, 5 -> System.out.println("Weekday");
    case 6, 7 -> System.out.println("Weekend");
    default -> System.out.println("Invalid day");
}
```

The case values are grouped because they lead to the same action.

### Nested `switch`

A `switch` may be placed inside another `switch` when a second choice depends on the first.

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
        break;

    default:
        System.out.println("Unknown department");
}
```

Keep nested switches small and clearly indented. For complex decision trees, separate methods may improve readability.

### 🗺️ Visual: `break` vs. Fall-Through

With `break` (normal use), when `day = 2`:

```text
case 1:  A();  break;     ✗ no match → skipped
case 2:  B();  break;     ✓ match → run B() → break → leave the switch
case 3:  C();  break;     (never reached)
```

Without `break` (fall-through), when `day = 2`:

```text
case 1:  A();             ✗ no match → skipped
case 2:  B();             ✓ match → run B()
case 3:  C();             ↓ no break, so it runs C() too
case 4:  D();  break;     ↓ runs D() → break → leave the switch
```

Once a case matches, Java keeps running every following case body until it reaches a `break` or the end of the `switch`.


## 8. ⚖️ Comparing Strings Correctly

Use `.equals()` to compare String contents.

```java
String first = new String("Java");
String second = new String("Java");

System.out.println(first.equals(second)); // true
System.out.println(first == second);      // false
```

- `first.equals(second)` compares the text.
- `first == second` checks whether both references point to the same object.

For String-based switch cases, Java matches the String value, not object identity.

```java
String command = "start";

switch (command) {
    case "start":
        System.out.println("Starting");
        break;
    case "stop":
        System.out.println("Stopping");
        break;
    default:
        System.out.println("Unknown command");
}
```

### 🗺️ Visual: `==` vs. `.equals()`

```java
String a = "hello";
String b = "hello";
String c = new String("hello");
```

```text
 variables               objects in memory

 a ───────────┐
              ├──►  "hello"        (same-text literals share one object)
 b ───────────┘

 c ──────────────►  "hello"        (separate object, created by new)
```

```text
a == b          → true    same object
a == c          → false   different objects
a.equals(c)     → true    same characters
```

`==` asks "are these the same object?". `.equals()` asks "do they contain the same text?". For String content, always use `.equals()`.


## 9. 🧠 Worked Algorithm Examples

These examples apply conditionals and loops to common problems.

### Find the largest of three numbers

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

Using `>=` ensures ties are handled. This prints `27`.

### Fibonacci number

Using the convention \(F(0)=0\), \(F(1)=1\), the sequence begins:

```text
0, 1, 1, 2, 3, 5, 8, 13, ...
```

An iterative approach:

```java
int n = 7;
int a = 0;
int b = 1;

if (n == 0) {
    System.out.println(0);
} else {
    for (int i = 2; i <= n; i++) {
        int next = a + b;
        a = b;
        b = next;
    }

    System.out.println(b);
}
```

This prints `13`, which is \(F(7)\). The special case for `n == 0` matters because the initial value of `b` is `1`.

This basic example assumes a non-negative input and values small enough to fit in `int`.

### Count occurrences of a digit

```java
int number = 12231;
int target = 2;
int count = 0;

while (number > 0) {
    int digit = number % 10;

    if (digit == target) {
        count++;
    }

    number /= 10;
}

System.out.println(count);
```

Output: `2`

The remainder gives the last digit; integer division by `10` removes that digit.

This version assumes a positive number. Zero and negative inputs require explicit handling.

### Reverse an integer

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

Output: `4321`

This version assumes a positive input and that the reversed value fits in `int`. Integer overflow is possible for sufficiently large values.

## 10. 🐛 Debugging Control Flow

When a program behaves unexpectedly:

1. Identify the condition or loop controlling the path.
2. Evaluate each condition with the actual values.
3. Trace variable changes one iteration at a time.
4. Check branch order and boundary operators (`>`, `>=`, `<`, `<=`).
5. Verify where `break`, `continue`, and loop updates occur.
6. Test boundary cases: zero, one, equal values, invalid choices, and values at thresholds.

### Common mistakes to avoid

- Putting a broad condition before a narrower condition in an `if-else-if` ladder.
- Using `>` where the boundary must be included.
- Assuming an `else` branch means “uppercase” without checking for other characters.
- Forgetting that a `do-while` executes at least once.
- Forgetting `break` in a traditional `switch` when fall-through is not intended.
- Using `==` to compare String contents.
- Failing to handle zero or invalid inputs in digit-processing algorithms.
- Assuming nested loops always have quadratic complexity.

## 🔑 Key Takeaways

- Conditionals choose execution paths; loops repeat statements.
- Loop selection depends on when the condition is checked and how the repetition is controlled.
- `break` exits the nearest enclosing loop or switch; `continue` skips the current loop iteration.
- Traditional switch cases can fall through; arrow-style cases do not.
- Correct condition ordering and boundary checks prevent subtle logic bugs.
- Dry runs and edge-case testing are essential when verifying algorithms.

---

⬅️ **Previous:** [Chapter 5 — Java Basics](../../05-java-basics/5.1-notes/) &nbsp;|&nbsp; 🏠 [Home](../../README.md) &nbsp;|&nbsp; **Next:** [Chapter 7 — Java Methods](../../07-java-methods/7.1-notes/) ➡️
