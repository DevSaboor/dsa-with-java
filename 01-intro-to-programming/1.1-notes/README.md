# 💻 Introduction to Programming, Language Types & Memory Management

---

## 1. 💡 What is Programming?

Computers ultimately execute instructions as machine-level operations represented in binary (`0`s and `1`s).

Writing programs directly in binary would be extremely difficult for humans, so programming languages provide a human-readable way to write instructions.

**Programming** is the process of writing instructions that tell a computer what to do using a programming language.

```mermaid
flowchart TD
    H["HUMAN"] -- "writes code" --> P["PROGRAMMING LANGUAGE<br/>(Java, Python, C++, ...)"]
    P -- "translated / compiled" --> M["MACHINE INSTRUCTIONS"]
    M --> C["COMPUTER"]
```

---

## 2. 🧬 Types of Programming Languages (Paradigms)

A **programming paradigm** is a style or approach used to structure programs.

Modern languages can support multiple paradigms.

### Procedural Programming

Procedural programming organizes a program as a sequence of steps, procedures, and functions.

The program generally follows an explicit order of instructions.

**Example flow:**

```text
Input number 1
      ↓
Input number 2
      ↓
Calculate sum
      ↓
Display result
```

Java, Python, C, and C++ can all be used with procedural programming techniques.

---

### Functional Programming

Functional programming emphasizes the use of functions to transform data.

A **pure function** produces an output based on its input without modifying external state.

Instead of changing existing data, functional programming often creates new values from existing data.

Functional programming is useful in areas where large amounts of data are processed through repeated transformations.

Python supports functional programming features.

---

### Object-Oriented Programming (OOP)

Object-oriented programming organizes software around **objects**, which combine data and behavior.

```text
Object = Data + Behavior
```

A **class** is a blueprint or template used to create objects.

An **object** is a specific instance of a class.

```text
Class: Student
├── name
├── rollNumber
└── marks
       │
       ▼
Object: Saboor
├── name = "Saboor"
├── rollNumber = 101
└── marks = 85
```

OOP helps organize complex programs into manageable components and makes code easier to maintain and reuse.

Java, C++, and Python support object-oriented programming.

> **Multi-paradigm languages:** A language can support more than one programming paradigm. For example, Java supports object-oriented and procedural programming, while Python supports procedural, functional, and object-oriented programming.

---

## 3. ⚖️ Static vs. Dynamic Typing

Programming languages differ in **when type information is checked**.

| Feature        | Static Typing                                                    | Dynamic Typing                                   |
| -------------- | ---------------------------------------------------------------- | ------------------------------------------------ |
| Type checking  | Mainly at compile time                                           | Mainly at runtime                                |
| Variable types | Types are associated with variables/expressions before execution | Types are determined during execution            |
| Type errors    | Many are detected before the program runs                        | Some appear only when the relevant code executes |
| Examples       | Java, C++                                                        | Python, JavaScript                               |

### Static Typing — Java

Java is statically typed.

```java
int a = 10;

a = 20;       // Valid
a = "Saboor"; // Compile-time error
```

The compiler detects that a `String` cannot be assigned to an `int` variable.

### Dynamic Typing — Python

Python is dynamically typed.

```python
a = 10
a = "Saboor"
```

The variable can refer to values of different types at different points during execution.

> **Important:** Static vs. dynamic typing is about when and how types are checked. It should not be reduced to simply "static languages require declarations and dynamic languages don't."

---

## 4. 🗄️ Stack and Heap Memory

During program execution, memory is commonly discussed in terms of areas such as **Stack Memory** and **Heap Memory**.

For basic Java learning:

* **Stack:** Stores local variables and method-call information. A reference variable can be stored here.
* **Heap:** Stores objects and arrays created during program execution.

The exact JVM memory model is more detailed than this simplified view, but this model is useful for understanding references in Java.

---

### Primitive Variables

Consider:

```java
int a = 10;
```

`a` is a **primitive variable** containing the value `10`.

It should **not** be taught as a reference variable pointing to an `Integer` object.

Conceptually:

```mermaid
flowchart LR
    subgraph STACK
        a["a = 10"]
    end
```

---

### Reference Variables

Now consider:

```java
int[] a = {1, 3, 5, 9};
```

`a` is a **reference variable**. It refers to an array object.

A simplified representation is:

```mermaid
flowchart LR
    subgraph STACK
        a["a"]
    end
    subgraph HEAP
        arr["[1, 3, 5, 9]"]
    end
    a --> arr
```

The reference stored by `a` allows the program to access the array object.

---

## 5. 🔗 Multiple References to the Same Object

More than one reference variable can refer to the same object.

```java
int[] a = {1, 3, 5, 9};
int[] b = a;
```

A simplified representation:

```mermaid
flowchart LR
    subgraph STACK
        a["a"]
        b["b"]
    end
    subgraph HEAP
        arr["[1, 3, 5, 9]"]
    end
    a --> arr
    b --> arr
```

Both `a` and `b` refer to the **same array object**.

---

## 6. 🧪 Object Mutation

Because both variables refer to the same object, modifying the object through one reference is visible through the other reference.

```java
a[0] = 99;
```

The array becomes:

```text
[99, 3, 5, 9]
```

Since `b` refers to the same array:

```java
System.out.println(b[0]);
```

produces:

```text
99
```

The important idea is:

```text
a ─────┐
       ├──> Same Array Object
b ─────┘
```

The variables do not contain two separate copies of the array.

---

## 7. ♻️ Reassignment and Garbage Collection

Consider:

```java
int[] a = {1, 2, 3};
a = new int[]{4, 5, 6};
```

After the second statement, `a` refers to the new array.

Conceptually:

**Before reassignment:**

```mermaid
flowchart LR
    subgraph STACK
        a["a"]
    end
    subgraph HEAP
        old["[1, 2, 3]"]
    end
    a --> old
```

**After reassignment:**

```mermaid
flowchart LR
    subgraph STACK
        a["a"]
    end
    subgraph HEAP
        old["[1, 2, 3]<br/>(no reference left)"]
        new["[4, 5, 6]"]
    end
    a --> new
```

If no other references point to `[1, 2, 3]`, that object becomes **unreachable**.

Java's **Garbage Collector (GC)** can eventually reclaim the memory occupied by unreachable objects.

> Garbage collection is automatic; the programmer does not manually free Java objects like in languages that use explicit memory deallocation.

---

## 🔑 Key Takeaways

* Programming is the process of giving a computer instructions through a programming language.
* A programming paradigm describes a style of organizing and writing programs.
* Procedural programming focuses on ordered procedures and steps.
* Functional programming emphasizes functions and transformations of data.
* OOP organizes software around objects containing data and behavior.
* Static typing performs much type checking before execution, while dynamic typing performs it during execution.
* Primitive variables store primitive values; reference variables refer to objects such as arrays.
* Multiple reference variables can refer to the same object.
* Mutating a shared object affects what is observed through all references to that object.
* Java's Garbage Collector can reclaim objects that are no longer reachable.

---

🏠 [Home](../../README.md) &nbsp;|&nbsp; **Next:** [Chapter 2 — Flow of Program](../../02-flow-of-program/2.1-notes/) ➡️
