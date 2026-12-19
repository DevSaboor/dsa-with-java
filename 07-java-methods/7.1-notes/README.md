# 🧩 Java Methods

A **method** is a named, reusable block of code that performs a task. A method runs when it is called, allowing you to organize logic, avoid duplication, and divide a program into manageable parts.

In Java, methods are declared inside classes or interfaces. The term *function* is commonly used in programming generally, but Java's usual term for these class-associated operations is *method*.

## 1. 🤔 Why Methods Matter

### The DRY principle

**DRY — Don't Repeat Yourself** — means avoiding duplicated knowledge and logic.

Suppose a program calculates the sum of two numbers repeatedly. Copying the same calculation and output statements into ten places makes later changes harder. A method lets you define the operation once and call it whenever needed.

```java
static int sum(int a, int b) {
    return a + b;
}
```

Calls:

```java
System.out.println(sum(3, 4));   // 7
System.out.println(sum(10, 20)); // 30
```

The method is written once but used multiple times.

## 2. 🧱 Method Syntax

```java
static int sum(int a, int b) {
    return a + b;
}
```

| Part | Meaning |
|---|---|
| `static` | Allows the method to be called through the class without creating an instance |
| `int` | Return type: the method returns an integer |
| `sum` | Method name |
| `int a, int b` | Parameters that receive the supplied values |
| `return a + b;` | Ends the method call and supplies the result |

`static` is a **non-access modifier**. `public`, `protected`, and `private` are access modifiers.

### Calling a method

```java
int answer = sum(5, 8);
System.out.println(answer); // 13
```

When `sum(5, 8)` is called, the values `5` and `8` are passed to the parameters `a` and `b`. The method returns `13`, which is assigned to `answer`.

**Terminology:**

- **Parameter:** A variable listed in the method declaration, such as `a` or `b`.
- **Argument:** A value or expression supplied when calling the method, such as `5` or `8`.
- **Method call/invocation:** The act of executing a method by calling it.

### 🗺️ Visual: Anatomy of a Method

```text
static int add(int a, int b) {
│      │   │   └─────┬─────┘
│      │   │         └── parameters (the inputs)
│      │   └──────────── method name
│      └──────────────── return type
└─────────────────────── modifier

    return a + b;         ← body: the work, plus the value handed back
}
```


## 3. ↩️ Return Types and `void`

A method's return type describes the kind of result it can provide to its caller.

### Returning a value

```java
static int square(int n) {
    return n * n;
}
```

The returned value can be stored, printed, or used in another expression.

```java
int result = square(6);
System.out.println(result); // 36
```

### `void` methods

A `void` method performs an action without returning a value.

```java
static void greet(String name) {
    System.out.println("Hello, " + name);
}
```

Call it like this:

```java
greet("Abdul");
```

You cannot assign the result of a `void` method to a variable:

```java
// int result = greet("Abdul"); // Compile-time error
```

### The `return` statement

For a non-`void` method, every possible path that completes normally must return a compatible value.

```java
static int absoluteValue(int n) {
    if (n < 0) {
        return -n;
    }

    return n;
}
```

Executing `return` immediately ends that method invocation and transfers control to the caller.

A `void` method can use a bare `return;` to exit early, but it cannot return a value.

```java
static void printPositive(int n) {
    if (n <= 0) {
        return;
    }

    System.out.println(n);
}
```

Statements placed after an unconditional `return` on the same reachable path are unreachable and can cause a compile-time error.

### Return type compatibility

The returned expression must be compatible with the declared return type.

```java
static double half(int n) {
    return n / 2.0;
}
```

The caller must also use the result compatibly:

```java
double result = half(5); // Valid
// String result = half(5); // Compile-time error
```

A compatible value may be returned through permitted conversions. Do not assume that every numeric conversion is exact; for example, converting an `int` to `float` can lose precision.

### 🗺️ Visual: What Happens During a Method Call

```mermaid
sequenceDiagram
    participant M as "main()"
    participant S as "add(a, b)"
    M->>S: "add(3, 4) — arguments are copied in"
    Note over S: "a = 3, b = 4, so a + b = 7"
    S-->>M: "return 7"
    Note over M: "main() continues using the returned value"
```


## 4. 🏷️ Static and Instance Methods

A `static` method belongs to the class rather than to an individual object.

```java
class Calculator {
    static int add(int a, int b) {
        return a + b;
    }
}
```

Call it using the class name:

```java
int result = Calculator.add(4, 6);
```

An instance method is called on an object:

```java
class Greeter {
    void greet() {
        System.out.println("Hello");
    }
}
```

```java
Greeter person = new Greeter();
person.greet();
```

A static method cannot directly access an instance field or call an instance method without an object reference. An instance method can access static members as well as instance members.

For the beginner examples in this chapter, `static` methods are convenient because they can be called directly from `main()`.

## 5. 📦 Pass-by-Value in Java

**Java is strictly pass-by-value.** Whenever a method is called, each parameter receives a copy of the argument's value.

What that value represents depends on the argument type.

### Primitive arguments

```java
static void change(int number) {
    number = 99;
}

public static void main(String[] args) {
    int value = 10;

    change(value);

    System.out.println(value); // 10
}
```

`number` receives a copy of `value`. Changing `number` does not change the caller's variable.

This also explains why a normal method cannot swap two caller-owned primitive variables just by swapping its parameters.

```java
static void swap(int a, int b) {
    int temp = a;
    a = b;
    b = temp;
}
```

Calling `swap(x, y)` changes only the local parameters. The caller's `x` and `y` remain unchanged.

### Object references and arrays

When an array or object is passed, the copied value is a reference to the object.

```java
static void changeFirst(int[] numbers) {
    numbers[0] = 99;
}

public static void main(String[] args) {
    int[] values = {1, 3, 5};

    changeFirst(values);

    System.out.println(values[0]); // 99
}
```

The caller and the parameter refer to the same array object, so modifying an array element is visible to the caller.

However, reassigning the local parameter does not reassign the caller's variable:

```java
static void replace(int[] numbers) {
    numbers = new int[]{7, 8, 9};
}

public static void main(String[] args) {
    int[] values = {1, 2, 3};

    replace(values);

    System.out.println(values[0]); // 1
}
```

The assignment changes only the local parameter `numbers`. It does not change `values`.

### What about Strings?

Strings are immutable: their contents cannot be changed after a String object is created.

```java
static void changeName(String name) {
    name = "Rahul";
}

public static void main(String[] args) {
    String original = "Kunal";

    changeName(original);

    System.out.println(original); // Kunal
}
```

Reassigning `name` does not change `original`. This is not an exception to pass-by-value; it follows the same reference-copy rule.

### 🗺️ Visual: Copies, References, and What the Caller Sees

**Primitive: the method gets a copy**

```text
main()                      change(int number)
┌─────────────┐             ┌──────────────┐
│ value = 10  │ ── copy ──► │ number = 10  │
└─────────────┘             └──────────────┘
                             number = 99    ← changes only the copy

Back in main(): value is still 10
```

**Array, changing an element: both names point to one array**

```text
changeFirst(values)  →  numbers[0] = 99

   values  ──┐
             ├──►  [ 99 | 3 | 5 ]     one array, two names,
   numbers ──┘                        so main() sees the 99
```

**Array, reassigning the parameter: only the local name moves**

```text
replace(values)  →  numbers = new int[]{7, 8, 9}

   values  ─────────►  [ 1 | 2 | 3 ]    main()'s variable still points here
   numbers ─────────►  [ 7 | 8 | 9 ]    only the local copy moved
```


### Summary

| Operation inside method | Effect on caller |
|---|---|
| Reassign a primitive parameter | Caller variable unchanged |
| Reassign an object-reference parameter | Caller reference unchanged |
| Mutate an object through the copied reference | Shared object's mutation can be visible |
| Mutate an array element through the copied reference | Array change is visible to the caller |

Conceptually, method calls have their own execution frames and local variables. Objects and arrays are typically represented in heap memory. Exact memory implementation details are JVM-dependent, so use stack/heap diagrams to understand reference sharing rather than as a universal rule for every variable.

## 6. 🔭 Variable Scope

**Scope** determines where a variable can be accessed in source code.

### Method parameters and local variables

Parameters and local variables declared inside a method are available within their permitted lexical scope, not in unrelated methods.

```java
static int square(int n) {
    int result = n * n;
    return result;
}
```

Here, `n` and `result` are local to `square()`. Code in `main()` cannot refer directly to them.

### Block scope

A block is a section of code enclosed in `{ }`.

```java
public static void main(String[] args) {
    int a = 10;

    if (a > 0) {
        a = 100;       // Can access and update outer 'a'
        int c = 99;    // Declared inside this block
        System.out.println(c);
    }

    System.out.println(a); // 100
    // System.out.println(c); // Compile-time error
}
```

Important rules:

- A variable declared in an outer scope can generally be accessed inside a nested block, subject to Java's other language rules.
- A local variable cannot be redeclared with the same name in an overlapping local-variable scope.
- A variable declared inside a block cannot be accessed outside that block.
- Once a block ends, its local variable's lexical scope ends. This does not mean Java guarantees its storage is immediately erased.

A new local variable can reuse a name after the earlier variable's scope has ended:

```java
if (true) {
    int c = 99;
}

int c = 900; // Valid: the earlier 'c' is out of scope
```

### Loop scope

```java
for (int i = 0; i < 3; i++) {
    System.out.println(i);
}

// System.out.println(i); // Compile-time error
```

The variable `i`, declared in the `for` header, is scoped to that loop statement. A variable declared inside a loop body is likewise limited to its declaring block.

### 🗺️ Visual: Which Variables Are Visible Where

```text
┌─ method ─────────────────────────────────────────┐
│  total                                           │
│  ┌─ for loop ─────────────────────────────────┐  │
│  │  i, square   (and total is still visible)  │  │
│  └────────────────────────────────────────────┘  │
│  after the loop: only total is visible           │
└──────────────────────────────────────────────────┘
```

A variable lives from the line where it is declared to the closing brace of the block it was declared in.


## 7. 👥 Shadowing

**Shadowing** occurs when a declaration with the same name takes precedence over another variable or field in a particular scope.

```java
class Shadowing {
    static int x = 90;

    public static void main(String[] args) {
        System.out.println(x); // 90

        int x = 40; // Local variable shadows the field
        System.out.println(x); // 40

        System.out.println(Shadowing.x); // 90
        fun(); // 90
    }

    static void fun() {
        System.out.println(x); // 90
    }
}
```

The local `x` in `main()` does not change the class-level field. The method `fun()` has its own scope and resolves `x` to the static field.

### Declaration is not initialization

```java
static int x = 90;

public static void main(String[] args) {
    int x;
    // System.out.println(x); // Compile-time error
    x = 40;
    System.out.println(x); // 40
}
```

Declaring the local `x` shadows the field within its scope. Reading the local variable before it has been definitely assigned causes a compile-time error. Java does not automatically initialize local variables to `0`, `false`, or `null`.

Fields do receive default values when not explicitly initialized; local variables must be definitely assigned before use.

## 8. 🎒 Variable-Length Arguments (Varargs)

Varargs let a method accept zero or more arguments of the same declared type.

```java
static void printNumbers(int... numbers) {
    System.out.println(java.util.Arrays.toString(numbers));
}
```

Calls:

```java
printNumbers(1, 2, 3); // [1, 2, 3]
printNumbers(8);       // [8]
printNumbers();        // []
```

Inside the method, `numbers` behaves as an array of type `int[]`.

### Varargs rules

- Declare a varargs parameter with three dots: `type... name`.
- A method can have at most one varargs parameter.
- If there are other parameters, the varargs parameter must be last.
- Varargs can accept zero arguments, one argument, or many arguments.

Valid:

```java
static void report(String title, int... scores) {
    System.out.println(title);
    System.out.println(java.util.Arrays.toString(scores));
}
```

Invalid:

```java
// static void report(int... scores, String title) { }
```

### Varargs overloading ambiguity

```java
static void demo(int... values) { }
static void demo(String... values) { }

// demo(); // Compile-time error: ambiguous
```

With no arguments, both overloads are applicable, and neither is more specific for this call. The compiler cannot choose one.

## 9. 🔀 Method Overloading

**Method overloading** means declaring multiple methods with the same name but different parameter lists.

```java
static int sum(int a, int b) {
    return a + b;
}

static int sum(int a, int b, int c) {
    return a + b + c;
}

static double sum(double a, double b) {
    return a + b;
}
```

Calls:

```java
System.out.println(sum(3, 4));       // 7
System.out.println(sum(3, 4, 5));    // 12
System.out.println(sum(2.5, 1.5));   // 4.0
```

The compiler selects an applicable overload based on the argument count, types, and Java's method-invocation rules. This is an example of **compile-time polymorphism**.

### What makes a valid overload?

Methods can be overloaded by changing:

- The number of parameters.
- The parameter types.
- The order of parameter types.

Return type alone is not sufficient.

```java
static int calculate(int a) {
    return a;
}

// Invalid: same name and same parameter list; return type alone differs.
// static double calculate(int a) { return a; }
```

Parameter names do not distinguish overloads either.

```java
static void display(int value) { }

// Invalid duplicate signature:
// static void display(int number) { }
```

### 🗺️ Visual: How Java Picks an Overload

```mermaid
flowchart TD
    A(["Method call, e.g. sum(3, 4)"]) --> B{"Any method with that name and a matching argument count?"}
    B -- "No" --> X["Compile-time error"]
    B -- "Yes" --> C{"Exact types, or a widening conversion like int to double?"}
    C -- "Yes" --> D["That overload is chosen"]
    C -- "No" --> E{"Does a varargs overload fit?"}
    E -- "Yes" --> F["The varargs overload is chosen"]
    E -- "No" --> X
```

Varargs overloads are tried **last**. (Java also tries boxing between the last two steps. You will meet that later.)


## 10. ⚙️ Method-Based Algorithms

Methods make algorithms reusable and easier to test independently.

### Check whether a number is prime

A prime number is an integer greater than `1` whose only positive divisors are `1` and itself.

```java
static boolean isPrime(int n) {
    if (n <= 1) {
        return false;
    }

    for (int c = 2; c <= n / c; c++) {
        if (n % c == 0) {
            return false;
        }
    }

    return true;
}
```

The loop only checks possible divisors up to the square root of `n`. If `n` has a factor larger than its square root, it must also have a factor smaller than its square root.

- Time complexity: \(O(\sqrt{n})\) for positive `n`.
- Extra space: \(O(1)\).

Using `c <= n / c` avoids the integer-overflow risk that can occur in `c * c <= n` for sufficiently large `int` values.

### Check a three-digit Armstrong number

A three-digit Armstrong number equals the sum of the cubes of its digits.

For example:

\[
153 = 1^3 + 5^3 + 3^3 = 153
\]

```java
static boolean isArmstrong(int n) {
    if (n < 100 || n > 999) {
        return false;
    }

    int original = n;
    int sum = 0;

    while (n > 0) {
        int digit = n % 10;
        sum += digit * digit * digit;
        n /= 10;
    }

    return sum == original;
}
```

The range check makes this method specifically for three-digit positive integers. A general Armstrong-number method would need a different rule for the number of digits.

To list all three-digit Armstrong numbers:

```java
for (int n = 100; n <= 999; n++) {
    if (isArmstrong(n)) {
        System.out.print(n + " ");
    }
}
```

## 11. 🐛 Debugging and Common Mistakes

- Confusing a parameter with an argument.
- Trying to store the result of a `void` method.
- Forgetting a return value on a path in a non-`void` method.
- Expecting primitive parameter changes to update caller variables.
- Assuming Java passes objects by reference rather than passing reference values by value.
- Assuming reassigning a reference parameter changes the caller's reference.
- Accessing a local variable outside its scope.
- Reading a local variable before it is initialized.
- Overloading methods using only different return types.
- Placing a varargs parameter before another parameter.
- Assuming a method named `isPrime` or `isArmstrong` handles every possible input without checking its defined range.

## 🔑 Key Takeaways

- Methods package logic into reusable units.
- Parameters receive copies of argument values; Java is always pass-by-value.
- A copied reference can still refer to a shared, mutable object.
- Scope controls where local variables can be used.
- Shadowing affects name resolution, not the value of the hidden field.
- Varargs accept a variable number of arguments through an array.
- Overloading uses different parameter lists, not merely different return types.
- Small methods make algorithms easier to reuse, debug, and test.

---

⬅️ **Previous:** [Chapter 6 — Java Control Flow](../../06-java-control-flow/6.1-notes/) &nbsp;|&nbsp; 🏠 [Home](../../README.md) &nbsp;|&nbsp; **Next:** Chapter 8 — Arrays *(coming soon)* ➡️
