# 📝 Assignment — Introduction to Programming

This assignment tests your understanding of programming paradigms, type checking, and Java references/memory.

---

## Q1. 🧬 Programming Paradigms

### Goal

Understand how procedural and functional programming approach data and program state differently.

### Question

Explain the difference between **procedural programming** and **functional programming**, particularly how they approach changing data.

### What to include

* How procedural programming organizes instructions
* How procedural programs commonly change/mutate program state
* How functional programming uses functions and generally favors avoiding mutation
* One simple example of each approach

<details>
<summary><b>Click to reveal the Answer</b></summary>

### Answer

**Procedural programming** organizes a program as a sequence of instructions that operate on data. The program can directly change the state of variables as it executes.

Example:

```text
x = 10
x = x + 5
```

Here, the value of `x` is changed from `10` to `15`.

**Functional programming** emphasizes functions that transform values and generally tries to avoid changing existing state through mutation. Instead of changing a value, a new value can be produced.

Conceptually:

```text
x = 10
y = x + 5
```

The original `x` remains `10`, while `y` contains the new value `15`.

The key difference is that procedural programming commonly uses **changing program state**, while functional programming generally emphasizes **transforming values without mutating existing state**.

</details>

### What this teaches

The difference between **changing state** and **transforming values**, and how this relates to procedural and functional programming.

---

## Q2. ⚖️ Static vs. Dynamic Typing

### Goal

Understand when different programming languages perform type checking and when type-related errors can be detected.

### Question

Compare **static typing** and **dynamic typing**.

Include:

1. When type checking occurs
2. When type-related errors may be detected
3. One example language for each

<details>
<summary><b>Click to reveal the Answer</b></summary>

### Answer

|                     | Static Typing                                                      | Dynamic Typing                                                 |
| ------------------- | ------------------------------------------------------------------ | -------------------------------------------------------------- |
| Type checking       | Generally performed before execution, typically during compilation | Generally performed during execution                           |
| Type-related errors | Many type errors can be detected before the program runs           | Type-related errors may appear when the relevant code executes |
| Example             | Java                                                               | Python                                                         |

For example, Java can detect an invalid assignment such as:

```java
int x = 10;
x = "Hello";
```

The program fails type checking because `x` is declared as an `int`.

In Python:

```python
x = 10
x = "Hello"
```

The variable can refer to a value of a different type during execution because Python is dynamically typed.

**Important:** Static vs. dynamic typing is about **when and how types are checked**. It is not simply about whether a language requires you to write a type next to every variable.

</details>

### What this teaches

The difference between **static and dynamic type checking**, including when type-related errors may be detected.

---

## Q3. 🗄️ Memory Trace: References and Heap Objects

### Goal

Practice tracing Java reference variables, reassignment, and garbage-collection eligibility.

### Starting point

Consider:

```java
int[] x = {100};
int[] y = x;
x = new int[]{200};
```

### Tasks

Trace the state after **each statement**.

For every step, show:

* What `x` refers to
* What `y` refers to
* Which array objects exist
* Whether the original `[100]` object is still reachable

You may draw your own Stack/Heap diagram.

<details>
<summary><b>Click to reveal the Answer</b></summary>

### Step 1

```java
int[] x = {100};
```

Conceptually:

```mermaid
flowchart LR
    subgraph STACK
        x["x"]
    end
    subgraph HEAP
        o["[100]"]
    end
    x --> o
```

* `x` refers to `[100]`
* `y` does not exist yet
* One array object exists
* `[100]` is reachable through `x`
* `[100]` is **not** eligible for garbage collection

---

### Step 2

```java
int[] y = x;
```

Conceptually:

```mermaid
flowchart LR
    subgraph STACK
        x["x"]
        y["y"]
    end
    subgraph HEAP
        o["[100]"]
    end
    x --> o
    y --> o
```

* `x` refers to `[100]`
* `y` refers to the **same** `[100]` array
* Only one array object exists
* `[100]` is reachable through both `x` and `y`
* `[100]` is **not** eligible for garbage collection

`y = x` does **not** create a copy of the array. Both variables refer to the same object.

---

### Step 3

```java
x = new int[]{200};
```

Conceptually:

```mermaid
flowchart LR
    subgraph STACK
        x["x"]
        y["y"]
    end
    subgraph HEAP
        a["[200]"]
        b["[100]"]
    end
    x --> a
    y --> b
```

* `x` now refers to `[200]`
* `y` still refers to `[100]`
* Two array objects exist: `[100]` and `[200]`
* `[100]` is still reachable through `y`
* `[100]` is **not** eligible for garbage collection

Reassigning `x` does not change what `y` refers to.

</details>

### What this teaches

Reference variables, shared references, reassignment, object identity, and garbage-collection eligibility.
