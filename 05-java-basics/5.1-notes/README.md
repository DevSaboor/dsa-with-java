# ☕ Java Basics: Execution, I/O, Data Types & Type Conversion

Java is now where the concepts from the previous chapters start becoming actual programs.

In this chapter, you'll learn how Java code is structured, how programs receive input and produce output, how primitive data types work, how Java converts between types, and how basic conditions and loops are written.

---

## 1. 🔄 How Java Programs Work

A Java program goes through two major stages:

```text
Source Code
   ↓
.java file
   ↓
javac Compiler
   ↓
Bytecode
   ↓
.class file
   ↓
  JVM
   ↓
Execution
```

### Compilation

When you write:

```text
javac Main.java
```

the Java compiler (`javac`) translates your source code into **bytecode**.

```text
Main.java → javac → Main.class
```

Bytecode is designed to be independent of a particular operating system or CPU architecture.

### Execution

When you run:

```text
java Main
```

the JVM loads and executes the bytecode.

Modern JVMs can interpret bytecode and also use a **JIT (Just-In-Time) compiler** to compile frequently executed parts into native machine instructions.

```mermaid
flowchart TD
    A[".class Bytecode"] --> J["JVM"]
    J --> I["Interpreter"]
    J --> T["JIT Compiler"]
    I --> M["Machine-level execution"]
    T --> M
```

### Why Java Is Platform Independent

The same compiled Java bytecode can generally run on different operating systems as long as a compatible JVM exists.

```mermaid
flowchart TD
    M["Main.class"] --> L["Linux JVM"]
    M --> W["Windows JVM"]
    M --> A["macOS JVM"]
    L --> LE["Execution"]
    W --> WE["Execution"]
    A --> AE["Execution"]
```

This is the basic idea behind:

> **Write Once, Run Anywhere**

The source code does not need to be rewritten for every operating system.

---

## 2. 🧱 Structure of a Java Program

A basic standalone Java application contains a class and an entry-point method.

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
}
```

Don't try to memorize every keyword yet. Understand what each part is doing.

---

### `public class Main`

This declares a class named `Main`.

If the class is declared `public`, the source file is normally named:

```text
Main.java
```

The filename must match the public class name.

For example:

```text
Student.java
```

would contain:

```text
public class Student
```

---

### `public static void main(String[] args)`

This is the standard entry point for a Java application.

Break it down:

| Part            | Meaning                                                          |
| --------------- | ---------------------------------------------------------------- |
| `public`        | Allows the JVM to access the method                              |
| `static`        | Allows the method to run without creating an object of the class |
| `void`          | The method does not return a value                               |
| `main`          | The recognized application entry-point name                      |
| `String[] args` | Stores command-line arguments                                    |

For now, the important thing is:

```text
main() = where a normal Java application starts execution
```

---

## 3. 📤 Output in Java

Java commonly uses `System.out` for console output.

### `println()`

```java
System.out.println("Hello");
System.out.println("World");
```

Output:

```text
Hello
World
```

`println()` prints the value and then moves to the next line.

### `print()`

```java
System.out.print("Hello ");
System.out.print("World");
```

Output:

```text
Hello World
```

`print()` does not automatically move to a new line.

### Quick Difference

```text
println() → print + new line
print()   → print only
```

---

## 4. 📦 Packages and Imports

### Package

A package organizes related Java classes.

Example:

```java
package com.example;
```

Packages are commonly represented through directory structures.

For example:

```text
com.example
```

can correspond conceptually to:

```text
com/
 └── example/
```

You don't need to go deep into package management yet. Just understand that packages help organize Java code.

### Import

An import allows a class from another package to be used without writing its fully qualified name every time.

Example:

```java
import java.util.Scanner;
```

This makes the `Scanner` class available to the program.

---

## 5. 🧮 Data Types

Java is **strongly typed**.

That means variables have a declared type.

```java
int marks = 85;
```

Here:

```text
int   → data type
marks → identifier
85    → literal
```

The type determines what kind of value the variable is intended to hold and what operations are available for it.

---

## 6. 🔢 Primitive Data Types

Java has eight primitive data types.

| Type      |  Typical Size | Purpose                         | Example                         |
| --------- | ------------: | ------------------------------- | ------------------------------- |
| `byte`    |        8 bits | Small integers                  | `byte age = 18;`                |
| `short`   |       16 bits | Small/medium integers           | `short year = 2026;`            |
| `int`     |       32 bits | General-purpose integers        | `int marks = 85;`               |
| `long`    |       64 bits | Large integers                  | `long population = 250000000L;` |
| `float`   |       32 bits | Single-precision decimal values | `float price = 99.5f;`          |
| `double`  |       64 bits | Double-precision decimal values | `double pi = 3.14159;`          |
| `char`    |       16 bits | UTF-16 code units               | `char grade = 'A';`             |
| `boolean` | JVM-dependent | Logical value                   | `boolean passed = true;`        |

### Important

Do not treat the table as:

> "Java always physically stores every primitive using exactly these memory rules."

The language specifies the value ranges and representations of the primitive types, while JVM implementation details can differ.

For everyday Java programming, the most commonly used primitives are:

```text
int
double
char
boolean
```

---

## 7. 🔢 Integer Types

### `byte`

Range:

```text
-128 to 127
```

Useful when working with small integer values or byte-oriented data.

### `short`

Range:

```text
-32,768 to 32,767
```

Less commonly used for ordinary application variables.

### `int`

Range:

```text
-2³¹ to 2³¹ - 1
```

`int` is the normal default choice for whole-number calculations.

Example:

```java
int marks = 87;
int rollNumber = 42;
```

### `long`

Used for integers outside the range of `int`.

Example:

```java
long population = 250000000L;
```

The `L` suffix tells Java that the literal is a `long`.

---

## 8. 💧 Floating-Point Types

Java provides:

```text
float
double
```

### `float`

Uses single-precision floating-point representation.

A literal normally requires `f` or `F`:

```java
float temperature = 36.5f;
```

### `double`

Uses double-precision floating-point representation.

Decimal literals are `double` by default:

```java
double temperature = 36.5;
```

For most ordinary decimal calculations, `double` is preferred.

---

## 9. 🔤 `char`

A `char` stores a single UTF-16 code unit.

```java
char grade = 'A';
```

Character literals use **single quotes**:

```text
'A'
'7'
'?'
```

Strings use **double quotes**:

```text
"Abdul"
"Java Basics"
```

Java also supports Unicode text:

```java
System.out.println("Hello");
System.out.println("السلام علیکم");
System.out.println("नमस्ते");
```

This allows Java programs to work with many writing systems.

---

## 10. ✅ `boolean`

A boolean represents one of two logical values:

```text
true
false
```

Example:

```java
boolean passed = true;
boolean loggedIn = false;
```

Booleans are heavily used with conditions:

```java
if (passed) {
    System.out.println("You passed.");
}
```

---

## 11. 🏷️ Identifiers vs Literals

These two terms are easy to confuse.

### Identifier

A name given to something in a program.

Examples:

```text
marks
rollNumber
Student
input
```

### Literal

A value written directly in the source code.

Examples:

```text
85
3.14
'A'
true
"Hello"
```

Example:

```java
int marks = 85;
```

```text
int   → type
marks → identifier
85    → literal
```

---

## 12. 👀 Numeric Literal Readability

Large numbers can become difficult to read.

Java allows underscores inside numeric literals:

```java
int population = 250_000_000;
```

The underscores are ignored by the compiler.

They exist only to improve readability.

```text
250000000
250_000_000
```

Both represent the same numeric value.

---

## 13. ⌨️ Taking Input with `Scanner`

Java's `Scanner` class can read input from the keyboard.

First import it:

```java
import java.util.Scanner;
```

Then create a scanner:

```java
Scanner input = new Scanner(System.in);
```

Conceptually:

```text
Keyboard
   ↓
System.in
   ↓
Scanner
   ↓
Your variable
```

---

### Common Scanner Methods

#### `nextInt()`

Reads an integer.

```java
int marks = input.nextInt();
```

#### `nextFloat()`

Reads a float.

```java
float temperature = input.nextFloat();
```

#### `nextDouble()`

Reads a double.

```java
double price = input.nextDouble();
```

#### `next()`

Reads the next token.

If the user enters:

```text
Abdul Saboor
```

then:

```java
input.next();
```

reads only:

```text
Abdul
```

#### `nextLine()`

Reads the remaining text on the current line.

It can read spaces.

```java
String name = input.nextLine();
```

---

## 14. ⚠️ The `nextInt()` + `nextLine()` Trap

A common beginner problem:

```java
int age = input.nextInt();
String name = input.nextLine();
```

After `nextInt()` reads the number, the Enter key's newline can remain in the input buffer.

Then `nextLine()` may immediately consume that leftover newline instead of waiting for the name.

A common solution is:

```java
int age = input.nextInt();
input.nextLine();

String name = input.nextLine();
```

The first `nextLine()` consumes the remaining newline.

This is one of those bugs that looks random until you understand what `Scanner` is actually reading.

---

## 15. 🔄 Type Conversion

Sometimes a value needs to be converted from one data type to another.

There are two major forms:

```text
Widening Conversion
        ↓
   Automatic

Narrowing Conversion
        ↓
Usually requires explicit casting
```

---

## 16. ➡️ Widening Conversion

Widening means converting a value to a type that can represent a broader range of values.

Example:

```java
int num = 55;
long value = num;
```

Java can perform this automatically.

Another example:

```java
int num = 55;
float value = num;
```

However, remember:

> Widening does not always mean perfectly lossless representation.

For example, some large integer values cannot be represented exactly by `float`.

The important beginner rule is:

```text
Compatible numeric type
        +
Conversion allowed automatically
        ↓
Widening conversion
```

---

## 17. ⬅️ Narrowing Conversion

Narrowing converts a value into a type with a more limited range or precision.

Example:

```java
float value = 67.89f;
int number = (int) value;
```

Result:

```text
67
```

The decimal portion is discarded.

This is called **explicit casting**.

General syntax:

```text
(targetType) value
```

Example:

```java
int number = (int) 67.89;
```

---

## 18. 💥 Overflow During Narrowing

Suppose an integer is converted to `byte`:

```java
byte value = (byte) 257;
```

A `byte` can represent only:

```text
-128 to 127
```

For an integral narrowing conversion, the result is determined from the low-order bits of the original value.

For `byte`, this behaves like:

```text
257 mod 256 = 1
```

Therefore:

```text
(byte) 257 → 1
```

This is **overflow/wrapping**, not ordinary rounding.

---

## 19. 📈 Type Promotion in Expressions

Java applies promotion rules when performing arithmetic.

### `byte`, `short`, and `char`

During most arithmetic operations, they are promoted to `int`.

For example:

```java
byte a = 10;
byte b = 20;

int result = a + b;
```

The expression:

```text
a + b
```

is evaluated as an `int`.

That is why this does not work without casting:

```java
byte result = a + b;
```

because the expression produces an `int`.

---

### Larger Types

If an expression contains a wider floating-point type, the other operands may be promoted accordingly.

A simplified hierarchy to remember:

```text
byte
short
char
   ↓
 int
   ↓
 long
   ↓
 float
   ↓
 double
```

This is a useful mental model for arithmetic promotion, but actual conversion rules depend on the specific expression.

---

## 20. 🧠 Example of Promotion

Consider:

```java
byte b = 42;
char c = 'a';
short s = 1024;
int i = 50000;
float f = 5.67f;
double d = 0.1234;
```

In:

```text
(f * b) + (i / c) - (d * s)
```

the operations are promoted roughly as:

```text
f * b
↓
float

i / c
↓
int

d * s
↓
double
```

Then:

```text
float + int - double
        ↓
      double
```

Therefore, the final expression has type:

```text
double
```

The important concept is not memorizing this exact example.

Understand that Java determines a common type for arithmetic expressions through **numeric promotion**.

---

## 21. 🔀 Basic Conditions

Java uses `if` and `else` for decisions.

Conceptually:

```text
Condition
   ↓
 true → execute block A
   │
false → execute block B
```

Example:

```java
if (marks >= 50) {
    System.out.println("Pass");
} else {
    System.out.println("Fail");
}
```

The condition produces a boolean result:

```text
true / false
```

---

## 22. 🔁 `while` Loop

A `while` loop is useful when you don't necessarily know the number of repetitions beforehand.

Structure:

```java
while (condition) {
    // repeat
}
```

Example:

```java
int count = 1;

while (count <= 5) {
    System.out.println(count);
    count++;
}
```

Execution:

```mermaid
flowchart TD
    A["Check condition"] --> B{"true?"}
    B -- "yes" --> C["body"]
    C --> D["update"]
    D --> E["check again"]
    E --> A
    B -- "no" --> F["exit"]
    F --> G(["LOOP COMPLETE"])
```

---

## 23. 🔂 `for` Loop

A `for` loop is convenient when the loop follows a clear initialization → condition → update pattern.

Example:

```java
for (int count = 1; count <= 5; count++) {
    System.out.println(count);
}
```

Structure:

```text
initialization
      ↓
  condition
      ↓
     body
      ↓
    update
      ↓
  condition
```

---

## 24. ⚖️ `while` vs `for`

| `while`                                              | `for`                                                                 |
| ---------------------------------------------------- | --------------------------------------------------------------------- |
| Useful when repetitions depend on a condition        | Useful when initialization, condition, and update are closely related |
| Can be used for unknown iteration counts             | Common for counter-controlled loops                                   |
| Initialization/update may be outside the loop header | Initialization/update usually appear in the loop header               |

Neither is universally "better."

Choose the one that expresses the logic clearly.

---

## 25. 🧪 Small Practical Programs

The following programs combine the concepts from this chapter.

### Sum of Two Numbers

The basic flow is:

```text
Read first number
      ↓
Read second number
      ↓
Add them
      ↓
Print result
```

The important concepts are:

* `Scanner`
* `int`
* arithmetic operators
* variables
* output

---

### Celsius → Fahrenheit

Formula:

```text
F = (C × 9 / 5) + 32
```

The program combines:

* input
* `float`/`double`
* arithmetic
* output

For decimal calculations, be careful about the types used in the expression.

---

## 26. 🐛 Debugging Java in VS Code

Debugging lets you pause a program and inspect what is happening instead of guessing.

Since you're using VS Code/Antigravity for your development workflow, the important concepts are the same even if the exact UI differs slightly between editors.

### Breakpoint

A breakpoint tells the debugger:

> Stop execution here.

You can place one beside a line of code.

---

### Step Over

Executes the current line and moves to the next line without entering a called method.

Conceptually:

```text
Current line
    ↓
execute
    ↓
next line
```

VS Code commonly maps this to:

```text
F10
```

---

### Step Into

If the current line calls another method, Step Into enters that method.

VS Code commonly maps this to:

```text
F11
```

---

### Continue / Resume

Continues execution until another breakpoint is reached or the program finishes.

---

### Variables

The debugger can show the current values of variables.

For example:

```text
marks = 87
count = 3
passed = true
```

This is extremely useful for understanding loops and tracking where your logic changes state.

---

## 🔑 Key Takeaways

* Java source code is compiled into bytecode, which is executed by the JVM.
* `public class Main` defines a class; a `public` class normally requires the matching filename.
* `main()` is the standard entry point for a Java application.
* `print()` stays on the current line; `println()` adds a new line.
* Java is strongly typed.
* Java has eight primitive types: `byte`, `short`, `int`, `long`, `float`, `double`, `char`, and `boolean`.
* `int` is the normal default choice for whole-number calculations.
* `double` is the normal default for decimal literals.
* `char` represents a UTF-16 code unit.
* `Scanner` can read different types of console input.
* `next()` reads a token; `nextLine()` reads a line.
* `nextInt()` followed by `nextLine()` can cause the common leftover-newline issue.
* Widening conversions can happen automatically.
* Narrowing conversions generally require explicit casting.
* Casting can discard precision or produce overflow/wrapping.
* `byte`, `short`, and `char` are generally promoted to `int` during arithmetic.
* `if/else` handles decisions.
* `while` and `for` handle repetition.
* Debuggers allow you to inspect program state instead of relying on `System.out.println()` everywhere.

---

⬅️ **Previous:** [Chapter 4 — Introduction to Java](../../04-intro-to-java/4.1-notes/) &nbsp;|&nbsp; 🏠 [Home](../../README.md) &nbsp;|&nbsp; **Next:** [Chapter 6 — Java Control Flow](../../06-java-control-flow/6.1-notes/) ➡️
